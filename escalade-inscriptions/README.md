# Inscriptions Course de l'Escalade (backend legacy)

Backend REST de gestion des inscriptions à la Course de l'Escalade, volontairement **legacy** pour servir de point de départ à une boucle de modernisation OpenRewrite + agent IA.

## Stack

| Élément | Version | Remarque |
|---|---|---|
| Spring Boot | 3.5.16 | cible de migration : Spring Boot 4 |
| Java | 17 | minimum imposé par Spring Boot 3.5 (Java 11 n'est pas supporté) |
| Tests | JUnit 4.13.2 | exécutés par le moteur JUnit Vintage |
| Base | H2 en mémoire | données initiales dans `data.sql` |

## Dette volontaire (matière pour OpenRewrite)

- Tests JUnit 4 : `@RunWith(SpringRunner.class)`, `@RunWith(MockitoJUnitRunner.class)`, `@Before`, `@Test(expected = ...)`, `ExpectedException`, `org.junit.Assert`.
- `@MockBean` (déprécié depuis Spring Boot 3.4, retiré en 4.0).
- Injection par champ avec `@Autowired`.
- Style Java 8/11 : DTO avec getters/setters au lieu de `record`, `Collectors.toList()`, classes anonymes, `new ResponseEntity<ErreurDto>(...)` sans diamond, chaînes concaténées.

## API

| Méthode | URL | Effet |
|---|---|---|
| GET | `/api/courses` | liste des courses avec places restantes |
| GET | `/api/courses/{id}` | détail d'une course |
| POST | `/api/courses` | crée une course |
| POST | `/api/courses/{id}/inscriptions` | inscrit un coureur (statut `EN_ATTENTE_PAIEMENT`) |
| GET | `/api/courses/{id}/inscriptions` | inscrits d'une course |
| GET | `/api/inscriptions/{id}` | détail d'une inscription |
| POST | `/api/inscriptions/{id}/confirmation` | confirme le paiement et attribue un dossard |
| DELETE | `/api/inscriptions/{id}` | annule l'inscription (libère la place) |

Règles métier : course complète, inscriptions closes après le départ, limites d'âge par course, un seul email actif par course, catégorie calculée (âge le jour de la course + sexe).

## Lancer

```bash
mvn test
mvn spring-boot:run
curl localhost:8080/api/courses
curl -X POST localhost:8080/api/courses/4/inscriptions -H 'Content-Type: application/json' \
  -d '{"nom":"Favre","prenom":"Lucie","email":"lucie@example.ch","dateNaissance":"1988-03-21","sexe":"F"}'
```

Console H2 : http://localhost:8080/h2-console (JDBC `jdbc:h2:mem:escalade`, user `sa`).
