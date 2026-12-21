package ch.escalade.inscriptions.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ch.escalade.inscriptions.domain.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    boolean existsByNomIgnoreCase(String nom);
}
