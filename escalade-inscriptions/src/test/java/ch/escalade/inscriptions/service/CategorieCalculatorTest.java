package ch.escalade.inscriptions.service;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;

import org.junit.Before;
import org.junit.Test;

import ch.escalade.inscriptions.domain.Sexe;

public class CategorieCalculatorTest {

    private static final LocalDate JOUR_COURSE = LocalDate.of(2027, 12, 4);

    private CategorieCalculator calculator;

    @Before
    public void setUp() {
        calculator = new CategorieCalculator();
    }

    @Test
    public void calculeLAgeLeJourDeLaCourse() {
        assertEquals(28, calculator.age(LocalDate.of(1998, 12, 5), JOUR_COURSE));
        assertEquals(30, calculator.age(LocalDate.of(1997, 12, 4), JOUR_COURSE));
    }

    @Test
    public void attribueLesCategories() {
        assertEquals("Femmes Poussins", calculator.categorie(LocalDate.of(2018, 1, 1), Sexe.F, JOUR_COURSE));
        assertEquals("Hommes Ecoliers", calculator.categorie(LocalDate.of(2014, 1, 1), Sexe.H, JOUR_COURSE));
        assertEquals("Hommes Juniors", calculator.categorie(LocalDate.of(2010, 1, 1), Sexe.H, JOUR_COURSE));
        assertEquals("Femmes Seniors", calculator.categorie(LocalDate.of(1995, 6, 15), Sexe.F, JOUR_COURSE));
        assertEquals("Hommes Veterans 1", calculator.categorie(LocalDate.of(1982, 3, 3), Sexe.H, JOUR_COURSE));
        assertEquals("Femmes Veterans 3", calculator.categorie(LocalDate.of(1960, 3, 3), Sexe.F, JOUR_COURSE));
    }
}
