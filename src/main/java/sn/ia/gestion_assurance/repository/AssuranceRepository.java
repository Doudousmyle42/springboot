package sn.ia.gestion_assurance.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sn.ia.gestion_assurance.entity.Assurance;

@Repository
public interface AssuranceRepository extends JpaRepository<Assurance, Long> {

    // Recherche par nom OU numéro (insensible à la casse) avec pagination
    @Query("SELECT a FROM Assurance a WHERE " +
           "LOWER(a.nomClient) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(a.numero) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Assurance> search(@Param("keyword") String keyword, Pageable pageable);

    // Liste paginée sans filtre
    Page<Assurance> findAll(Pageable pageable);
}
