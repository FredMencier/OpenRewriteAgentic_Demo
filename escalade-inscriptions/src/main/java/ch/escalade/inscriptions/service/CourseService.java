package ch.escalade.inscriptions.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ch.escalade.inscriptions.domain.Course;
import ch.escalade.inscriptions.domain.StatutInscription;
import ch.escalade.inscriptions.repository.CourseRepository;
import ch.escalade.inscriptions.repository.InscriptionRepository;

@Service
@Transactional(readOnly = true)
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private InscriptionRepository inscriptionRepository;

    public List<Course> lister() {
        return courseRepository.findAll();
    }

    public Course trouver(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Course " + id + " introuvable"));
    }

    public long placesRestantes(Course course) {
        long inscrits = inscriptionRepository.countByCourseIdAndStatutNot(course.getId(), StatutInscription.ANNULEE);
        return Math.max(0, course.getCapaciteMax() - inscrits);
    }

    @Transactional
    public Course creer(Course course) {
        if (courseRepository.existsByNomIgnoreCase(course.getNom())) {
            throw new InscriptionRefuseeException("Une course nommee '" + course.getNom() + "' existe deja");
        }
        if (course.getAgeMin() > course.getAgeMax()) {
            throw new InscriptionRefuseeException("L'age minimum doit etre inferieur ou egal a l'age maximum");
        }
        return courseRepository.save(course);
    }
}
