package ch.escalade.inscriptions.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.stubbing.Answer;

import ch.escalade.inscriptions.domain.Course;
import ch.escalade.inscriptions.domain.Inscription;
import ch.escalade.inscriptions.domain.Sexe;
import ch.escalade.inscriptions.domain.StatutInscription;
import ch.escalade.inscriptions.repository.InscriptionRepository;

@RunWith(MockitoJUnitRunner.class)
public class InscriptionServiceTest {

    @Rule
    public ExpectedException thrown = ExpectedException.none();

    @Mock
    private InscriptionRepository inscriptionRepository;

    @Mock
    private CourseService courseService;

    @Spy
    private CategorieCalculator categorieCalculator = new CategorieCalculator();

    @InjectMocks
    private InscriptionService service;

    private Course course;

    @Before
    public void setUp() {
        course = new Course("Course de l'Escalade", 7.3, LocalDateTime.now().plusMonths(2),
                4000, 18, 99, new BigDecimal("38.00"));
        course.setId(4L);
        when(courseService.trouver(4L)).thenReturn(course);
    }

    private Inscription demande(String email, LocalDate naissance) {
        Inscription i = new Inscription();
        i.setNom("Dupont");
        i.setPrenom("Marie");
        i.setEmail(email);
        i.setDateNaissance(naissance);
        i.setSexe(Sexe.F);
        return i;
    }

    @Test
    public void inscritUnCoureurEnAttenteDePaiement() {
        when(courseService.placesRestantes(course)).thenReturn(100L);
        when(inscriptionRepository.save(any(Inscription.class))).thenAnswer(new Answer<Inscription>() {
            @Override
            public Inscription answer(InvocationOnMock invocation) {
                return invocation.getArgument(0);
            }
        });

        Inscription resultat = service.inscrire(4L, demande("marie@example.ch", LocalDate.of(1990, 5, 12)));

        assertEquals(StatutInscription.EN_ATTENTE_PAIEMENT, resultat.getStatut());
        assertEquals(course, resultat.getCourse());
        assertEquals("Femmes Seniors", resultat.getCategorie());
        assertNull(resultat.getNumeroDossard());
    }

    @Test
    public void refuseUneCourseComplete() {
        when(courseService.placesRestantes(course)).thenReturn(0L);

        thrown.expect(InscriptionRefuseeException.class);
        thrown.expectMessage("complete");

        service.inscrire(4L, demande("marie@example.ch", LocalDate.of(1990, 5, 12)));
    }

    @Test
    public void refuseUnCoureurTropJeune() {
        when(courseService.placesRestantes(course)).thenReturn(100L);

        try {
            service.inscrire(4L, demande("junior@example.ch", LocalDate.now().minusYears(12)));
            org.junit.Assert.fail("Une exception etait attendue");
        } catch (InscriptionRefuseeException e) {
            verify(inscriptionRepository, never()).save(any(Inscription.class));
        }
    }

    @Test(expected = InscriptionRefuseeException.class)
    public void refuseUnDoublonDEmail() {
        when(courseService.placesRestantes(course)).thenReturn(100L);
        when(inscriptionRepository.existsByCourseIdAndEmailIgnoreCaseAndStatutNot(
                eq(4L), anyString(), eq(StatutInscription.ANNULEE))).thenReturn(true);

        service.inscrire(4L, demande("marie@example.ch", LocalDate.of(1990, 5, 12)));
    }

    @Test
    public void confirmeLePaiementEtAttribueUnDossard() {
        Inscription existante = demande("marie@example.ch", LocalDate.of(1990, 5, 12));
        existante.setId(10L);
        existante.setCourse(course);
        existante.setStatut(StatutInscription.EN_ATTENTE_PAIEMENT);
        when(inscriptionRepository.findWithCourse(10L)).thenReturn(existante);
        when(inscriptionRepository.findMaxNumeroDossard()).thenReturn(41);
        when(inscriptionRepository.save(existante)).thenReturn(existante);

        Inscription resultat = service.confirmerPaiement(10L);

        assertEquals(StatutInscription.CONFIRMEE, resultat.getStatut());
        assertEquals(Integer.valueOf(42), resultat.getNumeroDossard());
    }

    @Test(expected = RessourceIntrouvableException.class)
    public void signaleUneInscriptionIntrouvable() {
        when(inscriptionRepository.findWithCourse(99L)).thenReturn(null);
        service.annuler(99L);
    }
}
