package ch.escalade.inscriptions.web;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import ch.escalade.inscriptions.domain.Course;
import ch.escalade.inscriptions.domain.Inscription;
import ch.escalade.inscriptions.service.CourseService;
import ch.escalade.inscriptions.service.InscriptionService;
import ch.escalade.inscriptions.web.dto.CourseDto;
import ch.escalade.inscriptions.web.dto.InscriptionDto;
import ch.escalade.inscriptions.web.dto.InscriptionRequest;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private InscriptionService inscriptionService;

    @GetMapping
    public List<CourseDto> lister() {
        return courseService.lister().stream()
                .map(c -> DtoMapper.toDto(c, courseService.placesRestantes(c)))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public CourseDto detail(@PathVariable("id") Long id) {
        Course course = courseService.trouver(id);
        return DtoMapper.toDto(course, courseService.placesRestantes(course));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseDto creer(@Valid @RequestBody CourseDto dto) {
        Course course = courseService.creer(DtoMapper.toEntity(dto));
        return DtoMapper.toDto(course, course.getCapaciteMax());
    }

    @PostMapping("/{id}/inscriptions")
    @ResponseStatus(HttpStatus.CREATED)
    public InscriptionDto inscrire(@PathVariable("id") Long id, @Valid @RequestBody InscriptionRequest request) {
        Inscription inscription = inscriptionService.inscrire(id, DtoMapper.toEntity(request));
        return DtoMapper.toDto(inscription);
    }

    @GetMapping("/{id}/inscriptions")
    public List<InscriptionDto> inscriptions(@PathVariable("id") Long id) {
        return inscriptionService.listerParCourse(id).stream()
                .map(DtoMapper::toDto)
                .collect(Collectors.toList());
    }
}
