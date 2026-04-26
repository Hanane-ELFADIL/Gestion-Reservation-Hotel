package org.stock.gestionreservetion.repository;

import org.stock.gestionreservetion.model.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface ChambreRepository extends JpaRepository<Chambre, Long> {

    List<Chambre> findByDisponibleTrue();

    @Query("SELECT c FROM Chambre c WHERE c.id NOT IN " +
            "(SELECT r.chambre.id FROM Reservation r " +
            "WHERE r.statut != 'ANNULEE' " +
            "AND ((r.dateArrivee <= :dateDepart AND r.dateDepart >= :dateArrivee)))")
    List<Chambre> findChambresDisponibles(@Param("dateArrivee") LocalDate dateArrivee,
                                          @Param("dateDepart") LocalDate dateDepart);
}