package ch.escalade.inscriptions.web;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import ch.escalade.inscriptions.domain.Course;
import ch.escalade.inscriptions.domain.Inscription;
import ch.escalade.inscriptions.service.CourseService;
import ch.escalade.inscriptions.service.InscriptionRefuseeException;
import ch.escalade.inscriptions.service.InscriptionService;

@RunWith(SpringRunner.class)
@WebMvcTest(controllers = {CourseController.class, InscriptionController.class})
public class CourseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CourseService courseService;

    @MockBean
    private InscriptionService inscriptionService;

    private Course course() {
        Course c = new Course("Course Populaire", 4.8, LocalDateTime.of(2027, 12, 4, 16, 0),
                5000, 16, 99, new BigDecimal("32.00"));
        c.setId(3L);
        return c;
    }

    @Test
    public void listeLesCoursesAvecLesPlacesRestantes() throws Exception {
        Course c = course();
        when(courseService.lister()).thenReturn(Arrays.asList(c));
        when(courseService.placesRestantes(c)).thenReturn(4990L);

        mockMvc.perform(get("/api/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].nom", is("Course Populaire")))
                .andExpect(jsonPath("$[0].placesRestantes", is(4990)));
    }

    @Test
    public void rejetteUneInscriptionInvalide() throws Exception {
        String json = "{\"nom\":\"\",\"prenom\":\"Marie\",\"email\":\"pas-un-email\",\"sexe\":\"F\"}";

        mockMvc.perform(post("/api/courses/3/inscriptions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details", hasSize(3)));
    }

    @Test
    public void renvoieUnConflitQuandLaCourseEstComplete() throws Exception {
        when(inscriptionService.inscrire(eq(3L), any(Inscription.class)))
                .thenThrow(new InscriptionRefuseeException("La course 'Course Populaire' est complete"));
        String json = "{\"nom\":\"Dupont\",\"prenom\":\"Marie\",\"email\":\"marie@example.ch\","
                + "\"dateNaissance\":\"1990-05-12\",\"sexe\":\"F\"}";

        mockMvc.perform(post("/api/courses/3/inscriptions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message", is("La course 'Course Populaire' est complete")));
    }
}
