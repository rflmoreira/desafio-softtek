package br.com.softtek.catalogocursos.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import br.com.softtek.catalogocursos.model.Course;
import br.com.softtek.catalogocursos.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final ApplicationEventPublisher eventPublisher;

    public CourseService(CourseRepository courseRepository, ApplicationEventPublisher eventPublisher) {
        this.courseRepository = courseRepository;
        this.eventPublisher = eventPublisher;
    }

    public List<Course> listAll() {
        return courseRepository.findAll();
    }

    /**
     * Cria um novo curso e dispara um evento de domínio para que
     * outras partes do sistema possam reagir à criação.
     */
    public Course create(Course course) {
        Course savedCourse = courseRepository.save(course);
        eventPublisher.publishEvent(new CourseCreatedEvent(this, savedCourse));
        return savedCourse;
    }
}
