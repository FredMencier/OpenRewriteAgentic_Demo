package ch.escalade.inscriptions.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ch.escalade.inscriptions.domain.Inscription;
import ch.escalade.inscriptions.domain.StatutInscription;

public interface InscriptionRepository extends JpaRepository<Inscription, Long> {

    List<Inscription> findByCourseIdOrderByNomAscPrenomAsc(Long courseId);

    long countByCourseIdAndStatutNot(Long courseId, StatutInscription statut);

    boolean existsByCourseIdAndEmailIgnoreCaseAndStatutNot(Long courseId, String email, StatutInscription statut);

    @Query("select coalesce(max(i.numeroDossard), 0) from Inscription i")
    Integer findMaxNumeroDossard();

    @Query("select i from Inscription i join fetch i.course where i.id = :id")
    Inscription findWithCourse(@Param("id") Long id);
}
