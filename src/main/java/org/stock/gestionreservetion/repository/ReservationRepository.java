package org.stock.gestionreservetion.repository;

import org.stock.gestionreservetion.model.Reservation;
import org.stock.gestionreservetion.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClient(Utilisateur client);
    List<Reservation> findByClientOrderByDateReservationDesc(Utilisateur client);
    List<Reservation> findAllByOrderByDateReservationDesc();
}