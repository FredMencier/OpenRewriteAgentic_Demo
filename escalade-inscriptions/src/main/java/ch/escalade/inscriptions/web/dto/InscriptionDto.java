package ch.escalade.inscriptions.web.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ch.escalade.inscriptions.domain.Sexe;
import ch.escalade.inscriptions.domain.StatutInscription;

public class InscriptionDto {

    private Long id;
    private Long courseId;
    private String course;
    private String nom;
    private String prenom;
    private String email;
    private LocalDate dateNaissance;
    private Sexe sexe;
    private String club;
    private String categorie;
    private Integer numeroDossard;
    private StatutInscription statut;
    private LocalDateTime dateInscription;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }
    public Sexe getSexe() { return sexe; }
    public void setSexe(Sexe sexe) { this.sexe = sexe; }
    public String getClub() { return club; }
    public void setClub(String club) { this.club = club; }
    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public Integer getNumeroDossard() { return numeroDossard; }
    public void setNumeroDossard(Integer numeroDossard) { this.numeroDossard = numeroDossard; }
    public StatutInscription getStatut() { return statut; }
    public void setStatut(StatutInscription statut) { this.statut = statut; }
    public LocalDateTime getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDateTime dateInscription) { this.dateInscription = dateInscription; }
}
