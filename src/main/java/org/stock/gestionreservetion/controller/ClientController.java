package org.stock.gestionreservetion.controller;

import org.stock.gestionreservetion.model.Chambre;
import org.stock.gestionreservetion.model.Reservation;
import org.stock.gestionreservetion.model.Utilisateur;
import org.stock.gestionreservetion.repository.ChambreRepository;
import org.stock.gestionreservetion.repository.ReservationRepository;
import org.stock.gestionreservetion.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Controller
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ChambreRepository chambreRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    // Page accueil client
    @GetMapping("/accueil")
    public String accueil(Model model, Authentication authentication) {
        Utilisateur client = utilisateurRepository.findByEmail(authentication.getName()).orElse(null);
        model.addAttribute("client", client);
        model.addAttribute("chambresDisponibles", chambreRepository.findByDisponibleTrue());
        return "client/accueil";
    }

    // Recherche chambres disponibles
    @GetMapping("/chambres")
    public String rechercherChambres(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateArrivee,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDepart,
            Model model) {

        List<Chambre> chambres;
        if (dateArrivee != null && dateDepart != null) {
            chambres = chambreRepository.findChambresDisponibles(dateArrivee, dateDepart);
            model.addAttribute("dateArrivee", dateArrivee);
            model.addAttribute("dateDepart", dateDepart);
        } else {
            chambres = chambreRepository.findByDisponibleTrue();
        }
        model.addAttribute("chambres", chambres);
        return "client/chambres";
    }

    // Formulaire reservation
    @GetMapping("/reserver/{chambreId}")
    public String reserverForm(
            @PathVariable Long chambreId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateArrivee,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDepart,
            Model model) {

        Chambre chambre = chambreRepository.findById(chambreId).orElse(null);
        model.addAttribute("chambre", chambre);
        model.addAttribute("dateArrivee", dateArrivee);
        model.addAttribute("dateDepart", dateDepart);
        return "client/reservation-form";
    }

    // Sauvegarder reservation
    @PostMapping("/reserver")
    public String sauvegarderReservation(
            @RequestParam Long chambreId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateArrivee,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDepart,
            Authentication authentication) {

        Utilisateur client = utilisateurRepository.findByEmail(authentication.getName()).orElse(null);
        Chambre chambre = chambreRepository.findById(chambreId).orElse(null);

        if (client != null && chambre != null) {
            Reservation reservation = new Reservation();
            reservation.setClient(client);
            reservation.setChambre(chambre);
            reservation.setDateArrivee(dateArrivee);
            reservation.setDateDepart(dateDepart);

            long nbNuits = ChronoUnit.DAYS.between(dateArrivee, dateDepart);
            reservation.setMontantTotal(chambre.getPrix() * nbNuits);

            reservationRepository.save(reservation);
        }
        return "redirect:/client/mes-reservations";
    }

    // Mes reservations
    @GetMapping("/mes-reservations")
    public String mesReservations(Model model, Authentication authentication) {
        Utilisateur client = utilisateurRepository.findByEmail(authentication.getName()).orElse(null);
        if (client != null) {
            model.addAttribute("reservations", reservationRepository.findByClientOrderByDateReservationDesc(client));
        }
        return "client/mes-reservations";
    }

    // Annuler reservation
    @GetMapping("/annuler-reservation/{id}")
    public String annulerReservation(@PathVariable Long id, Authentication authentication) {
        Reservation reservation = reservationRepository.findById(id).orElse(null);
        Utilisateur client = utilisateurRepository.findByEmail(authentication.getName()).orElse(null);

        if (reservation != null && reservation.getClient().getId().equals(client.getId())) {
            reservation.setStatut("ANNULEE");
            reservationRepository.save(reservation);
        }
        return "redirect:/client/mes-reservations";
    }
}