package sn.ia.gestion_assurance.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sn.ia.gestion_assurance.entity.Type;

@Repository
public interface TypeRepository extends JpaRepository<Type, Long> {

    @Query("SELECT t FROM Type t WHERE LOWER(t.libelle) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Type> search(@Param("keyword") String keyword, Pageable pageable);

    Page<Type> findAll(Pageable pageable);
}
