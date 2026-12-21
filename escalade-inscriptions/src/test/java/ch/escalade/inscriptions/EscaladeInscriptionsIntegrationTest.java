package ch.escalade.inscriptions;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class EscaladeInscriptionsIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void chargeLesCoursesDeLEscalade() throws Exception {
        mockMvc.perform(get("/api/courses/4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom", is("Course de l'Escalade")))
                .andExpect(jsonPath("$.placesRestantes", is(4000)));
    }

    @Test
    public void parcoursCompletInscriptionPaiementAnnulation() throws Exception {
        String json = "{\"nom\":\"Favre\",\"prenom\":\"Lucie\",\"email\":\"Lucie.Favre@Example.ch\","
                + "\"dateNaissance\":\"1988-03-21\",\"sexe\":\"F\",\"club\":\"Stade Geneve\"}";

        MvcResult creation = mockMvc.perform(post("/api/courses/4/inscriptions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.statut", is("EN_ATTENTE_PAIEMENT")))
                .andExpect(jsonPath("$.email", is("lucie.favre@example.ch")))
                .andExpect(jsonPath("$.categorie", is("Femmes Seniors")))
                .andReturn();
        JsonNode inscription = objectMapper.readTree(creation.getResponse().getContentAsString());
        long id = inscription.get("id").asLong();

        mockMvc.perform(post("/api/courses/4/inscriptions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isConflict());

        mockMvc.perform(post("/api/inscriptions/" + id + "/confirmation"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut", is("CONFIRMEE")))
                .andExpect(jsonPath("$.numeroDossard", notNullValue()));

        mockMvc.perform(get("/api/courses/4"))
                .andExpect(jsonPath("$.placesRestantes", is(3999)));

        mockMvc.perform(delete("/api/inscriptions/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statut", is("ANNULEE")));

        mockMvc.perform(get("/api/courses/4"))
                .andExpect(jsonPath("$.placesRestantes", is(4000)));
    }

    @Test
    public void renvoie404PourUneCourseInconnue() throws Exception {
        mockMvc.perform(get("/api/courses/999"))
                .andExpect(status().isNotFound());
    }
}
