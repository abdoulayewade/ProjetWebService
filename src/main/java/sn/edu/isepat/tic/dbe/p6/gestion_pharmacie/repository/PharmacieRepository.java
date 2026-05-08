package sn.edu.isepat.tic.dbe.p6.gestion_pharmacie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepat.tic.dbe.p6.gestion_pharmacie.Entities.Pharmacie;

import java.util.List;

public interface PharmacieRepository extends JpaRepository<Pharmacie , Integer> {
    boolean existsByNomAndLocalite(String nom, String localite);
}
