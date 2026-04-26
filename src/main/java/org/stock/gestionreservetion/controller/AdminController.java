package org.stock.gestionreservetion.controller;

import org.stock.gestionreservetion.model.Chambre;
import org.stock.gestionreservetion.model.Reservation;
import org.stock.gestionreservetion.repository.ChambreRepository;
import org.stock.gestionreservetion.repository.ReservationRepository;
import org.stock.gestionreservetion.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private ChambreRepository chambreRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalChambres", chambreRepository.count());
        model.addAttribute("totalReservations", reservationRepository.count());
        model.addAttribute("totalClients", utilisateurRepository.count());
        model.addAttribute("reservationsRecentes", reservationRepository.findAllByOrderByDateReservationDesc());
        return "admin/dashboard";
    }

    // Liste des chambres
    @GetMapping("/chambres")
    public String listeChambres(Model model) {
        model.addAttribute("chambres", chambreRepository.findAll());
        return "admin/chambres";
    }

    // Formulaire ajout chambre
    @GetMapping("/chambres/ajouter")
    public String ajouterChambreForm(Model model) {
        model.addAttribute("chambre", new Chambre());
        return "admin/chambre-form";
    }

    // Sauvegarder chambre
    @PostMapping("/chambres/sauvegarder")
    public String sauvegarderChambre(@ModelAttribute Chambre chambre) {
        chambreRepository.save(chambre);
        return "redirect:/admin/chambres";
    }

    // Formulaire modifier chambre
    @GetMapping("/chambres/modifier/{id}")
    public String modifierChambreForm(@PathVariable Long id, Model model) {
        Chambre chambre = chambreRepository.findById(id).orElse(null);
        model.addAttribute("chambre", chambre);
        return "admin/chambre-form";
    }

    // Supprimer chambre
    @GetMapping("/chambres/supprimer/{id}")
    public String supprimerChambre(@PathVariable Long id) {
        chambreRepository.deleteById(id);
        return "redirect:/admin/chambres";
    }

    // Liste des reservations
    @GetMapping("/reservations")
    public String listeReservations(Model model) {
        model.addAttribute("reservations", reservationRepository.findAllByOrderByDateReservationDesc());
        return "admin/reservations";
    }

    // Confirmer reservation
    @GetMapping("/reservations/confirmer/{id}")
    public String confirmerReservation(@PathVariable Long id) {
        Reservation reservation = reservationRepository.findById(id).orElse(null);
        if (reservation != null) {
            reservation.setStatut("CONFIRMEE");
            reservationRepository.save(reservation);
        }
        return "redirect:/admin/reservations";
    }

    // Annuler reservation
    @GetMapping("/reservations/annuler/{id}")
    public String annulerReservation(@PathVariable Long id) {
        Reservation reservation = reservationRepository.findById(id).orElse(null);
        if (reservation != null) {
            reservation.setStatut("ANNULEE");
            reservationRepository.save(reservation);
        }
        return "redirect:/admin/reservations";
    }

    // Liste des clients
    @GetMapping("/clients")
    public String listeClients(Model model) {
        model.addAttribute("clients", utilisateurRepository.findAll());
        return "admin/clients";
    }
}