package ch.escalade.inscriptions.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ch.escalade.inscriptions.domain.Course;
import ch.escalade.inscriptions.domain.Inscription;
import ch.escalade.inscriptions.domain.StatutInscription;
import ch.escalade.inscriptions.repository.InscriptionRepository;

@Service
@Transactional
public class InscriptionService {

    @Autowired
    private InscriptionRepository inscriptionRepository;

    @Autowired
    private CourseService courseService;

    @Autowired
    private CategorieCalculator categorieCalculator;

    public Inscription inscrire(Long courseId, Inscription demande) {
        Course course = courseService.trouver(courseId);

        if (LocalDateTime.now().isAfter(course.getDateDepart())) {
            throw new InscriptionRefuseeException("Les inscriptions pour '" + course.getNom() + "' sont closes");
        }
        if (courseService.placesRestantes(course) <= 0) {
            throw new InscriptionRefuseeException("La course '" + course.getNom() + "' est complete");
        }
        int age = categorieCalculator.age(demande.getDateNaissance(), course.getDateDepart().toLocalDate());
        if (age < course.getAgeMin() || age > course.getAgeMax()) {
            throw new InscriptionRefuseeException("Age " + age + " hors limites pour '" + course.getNom()
                    + "' (" + course.getAgeMin() + "-" + course.getAgeMax() + " ans)");
        }
        if (inscriptionRepository.existsByCourseIdAndEmailIgnoreCaseAndStatutNot(
                courseId, demande.getEmail(), StatutInscription.ANNULEE)) {
            throw new InscriptionRefuseeException("L'email " + demande.getEmail() + " est deja inscrit a cette course");
        }

        demande.setCourse(course);
        demande.setCategorie(categorieCalculator.categorie(
                demande.getDateNaissance(), demande.getSexe(), course.getDateDepart().toLocalDate()));
        demande.setStatut(StatutInscription.EN_ATTENTE_PAIEMENT);
        demande.setDateInscription(LocalDateTime.now());
        return inscriptionRepository.save(demande);
    }

    @Transactional(readOnly = true)
    public Inscription trouver(Long id) {
        Inscription inscription = inscriptionRepository.findWithCourse(id);
        if (inscription == null) {
            throw new RessourceIntrouvableException("Inscription " + id + " introuvable");
        }
        return inscription;
    }

    @Transactional(readOnly = true)
    public List<Inscription> listerParCourse(Long courseId) {
        courseService.trouver(courseId);
        return inscriptionRepository.findByCourseIdOrderByNomAscPrenomAsc(courseId);
    }

    /**
     * Confirme le paiement et attribue un numero de dossard.
     */
    public Inscription confirmerPaiement(Long id) {
        Inscription inscription = trouver(id);
        if (inscription.getStatut() != StatutInscription.EN_ATTENTE_PAIEMENT) {
            throw new InscriptionRefuseeException("Seule une inscription en attente de paiement peut etre confirmee");
        }
        Integer max = inscriptionRepository.findMaxNumeroDossard();
        inscription.setNumeroDossard(max + 1);
        inscription.setStatut(StatutInscription.CONFIRMEE);
        return inscriptionRepository.save(inscription);
    }

    public Inscription annuler(Long id) {
        Inscription inscription = trouver(id);
        if (inscription.getStatut() == StatutInscription.ANNULEE) {
            throw new InscriptionRefuseeException("L'inscription " + id + " est deja annulee");
        }
        inscription.setStatut(StatutInscription.ANNULEE);
        return inscriptionRepository.save(inscription);
    }
}
