package br.com.softtek.catalogocursos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.softtek.catalogocursos.model.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

}