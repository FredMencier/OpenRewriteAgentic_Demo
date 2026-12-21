package ch.escalade.inscriptions.web.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CourseDto {

    private Long id;

    @NotBlank
    private String nom;

    @NotNull
    @Positive
    private Double distanceKm;

    @NotNull
    private LocalDateTime dateDepart;

    @NotNull
    @Min(1)
    private Integer capaciteMax;

    @NotNull
    @Min(0)
    private Integer ageMin;

    @NotNull
    @Max(120)
    private Integer ageMax;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal tarif;

    private Long placesRestantes;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public Double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(Double distanceKm) { this.distanceKm = distanceKm; }
    public LocalDateTime getDateDepart() { return dateDepart; }
    public void setDateDepart(LocalDateTime dateDepart) { this.dateDepart = dateDepart; }
    public Integer getCapaciteMax() { return capaciteMax; }
    public void setCapaciteMax(Integer capaciteMax) { this.capaciteMax = capaciteMax; }
    public Integer getAgeMin() { return ageMin; }
    public void setAgeMin(Integer ageMin) { this.ageMin = ageMin; }
    public Integer getAgeMax() { return ageMax; }
    public void setAgeMax(Integer ageMax) { this.ageMax = ageMax; }
    public BigDecimal getTarif() { return tarif; }
    public void setTarif(BigDecimal tarif) { this.tarif = tarif; }
    public Long getPlacesRestantes() { return placesRestantes; }
    public void setPlacesRestantes(Long placesRestantes) { this.placesRestantes = placesRestantes; }
}
