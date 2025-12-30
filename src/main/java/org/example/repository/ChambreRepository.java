package org.example.repository;

import org.example.model.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findByDisponible(boolean disponible);
    List<Chambre> findByTypeAndDisponible(String type, boolean disponible);
}
