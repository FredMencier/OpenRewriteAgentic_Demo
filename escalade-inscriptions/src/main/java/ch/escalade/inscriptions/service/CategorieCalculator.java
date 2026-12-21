package ch.escalade.inscriptions.service;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.stereotype.Component;

import ch.escalade.inscriptions.domain.Sexe;

/**
 * Calcule la categorie d'un coureur a partir de son age le jour de la course.
 */
@Component
public class CategorieCalculator {

    public int age(LocalDate dateNaissance, LocalDate dateReference) {
        return Period.between(dateNaissance, dateReference).getYears();
    }

    public String categorie(LocalDate dateNaissance, Sexe sexe, LocalDate dateCourse) {
        int age = age(dateNaissance, dateCourse);
        String prefixe = sexe == Sexe.F ? "Femmes" : "Hommes";
        String tranche;
        if (age <= 10) {
            tranche = "Poussins";
        } else if (age <= 15) {
            tranche = "Ecoliers";
        } else if (age <= 19) {
            tranche = "Juniors";
        } else if (age <= 39) {
            tranche = "Seniors";
        } else if (age <= 49) {
            tranche = "Veterans 1";
        } else if (age <= 59) {
            tranche = "Veterans 2";
        } else {
            tranche = "Veterans 3";
        }
        return prefixe + " " + tranche;
    }
}
