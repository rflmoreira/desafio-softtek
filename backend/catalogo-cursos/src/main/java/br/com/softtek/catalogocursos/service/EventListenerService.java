package br.com.softtek.catalogocursos.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class EventListenerService {

    private static final Logger logger = LoggerFactory.getLogger(EventListenerService.class);
    private final List<CourseCreatedEvent> events = new ArrayList<>();

    @EventListener
    public void onCourseCreated(CourseCreatedEvent event) {
        logger.info("EVENTO RECEBIDO: Curso '{}' (ID: {}) foi criado.",
                event.getCourse().getTitulo(),
                event.getCourse().getId());
        events.add(event);
    }

    /**
     * Retorna uma cópia imutável da lista de eventos capturados.
     */
    public List<CourseCreatedEvent> getEvents() {
        return List.copyOf(events);
    }
}