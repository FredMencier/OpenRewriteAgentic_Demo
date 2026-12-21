package ch.escalade.inscriptions.web;

import ch.escalade.inscriptions.domain.Course;
import ch.escalade.inscriptions.domain.Inscription;
import ch.escalade.inscriptions.web.dto.CourseDto;
import ch.escalade.inscriptions.web.dto.InscriptionDto;
import ch.escalade.inscriptions.web.dto.InscriptionRequest;

public final class DtoMapper {

    private DtoMapper() {
    }

    public static CourseDto toDto(Course course, long placesRestantes) {
        CourseDto dto = new CourseDto();
        dto.setId(course.getId());
        dto.setNom(course.getNom());
        dto.setDistanceKm(course.getDistanceKm());
        dto.setDateDepart(course.getDateDepart());
        dto.setCapaciteMax(course.getCapaciteMax());
        dto.setAgeMin(course.getAgeMin());
        dto.setAgeMax(course.getAgeMax());
        dto.setTarif(course.getTarif());
        dto.setPlacesRestantes(placesRestantes);
        return dto;
    }

    public static Course toEntity(CourseDto dto) {
        return new Course(dto.getNom(), dto.getDistanceKm(), dto.getDateDepart(), dto.getCapaciteMax(),
                dto.getAgeMin(), dto.getAgeMax(), dto.getTarif());
    }

    public static Inscription toEntity(InscriptionRequest request) {
        Inscription inscription = new Inscription();
        inscription.setNom(request.getNom().trim());
        inscription.setPrenom(request.getPrenom().trim());
        inscription.setEmail(request.getEmail().trim().toLowerCase());
        inscription.setDateNaissance(request.getDateNaissance());
        inscription.setSexe(request.getSexe());
        inscription.setClub(request.getClub());
        return inscription;
    }

    public static InscriptionDto toDto(Inscription inscription) {
        InscriptionDto dto = new InscriptionDto();
        dto.setId(inscription.getId());
        dto.setCourseId(inscription.getCourse().getId());
        dto.setCourse(inscription.getCourse().getNom());
        dto.setNom(inscription.getNom());
        dto.setPrenom(inscription.getPrenom());
        dto.setEmail(inscription.getEmail());
        dto.setDateNaissance(inscription.getDateNaissance());
        dto.setSexe(inscription.getSexe());
        dto.setClub(inscription.getClub());
        dto.setCategorie(inscription.getCategorie());
        dto.setNumeroDossard(inscription.getNumeroDossard());
        dto.setStatut(inscription.getStatut());
        dto.setDateInscription(inscription.getDateInscription());
        return dto;
    }
}
