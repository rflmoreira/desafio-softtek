package br.com.softtek.catalogocursos.service;

import org.springframework.context.ApplicationEvent;
import br.com.softtek.catalogocursos.model.Course;

public class CourseCreatedEvent extends ApplicationEvent {

    private final Course course;

    public CourseCreatedEvent(Object source, Course course) {
        super(source);
        this.course = course;
    }

    public Course getCourse() {
        return course;
    }
}

