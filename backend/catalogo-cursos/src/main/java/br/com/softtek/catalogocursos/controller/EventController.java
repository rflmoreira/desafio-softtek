package br.com.softtek.catalogocursos.controller;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.softtek.catalogocursos.service.CourseCreatedEvent;
import br.com.softtek.catalogocursos.service.EventListenerService;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventListenerService eventListenerService;

    public EventController(EventListenerService eventListenerService) {
        this.eventListenerService = eventListenerService;
    }

    /**
     * Retorna todos os eventos de CourseCreated capturados em memória.
     * Útil para inspeção e auditoria durante o desenvolvimento.
     */
    @GetMapping
    public List<EventInfo> getEvents() {
        return eventListenerService.getEvents().stream()
                .map(event -> new EventInfo(
                        "CourseCreated",
                        event.getCourse().getId(),
                        event.getCourse().getTitulo(),
                        event.getCourse().getCategoria(),
                        event.getCourse().getCargaHoraria(),
                        event.getTimestamp()
                ))
                .collect(Collectors.toList());
    }

    /**
     * DTO para representar informações do evento de forma simplificada.
     */
    public static class EventInfo {
        private final String eventType;
        private final Long courseId;
        private final String courseTitulo;
        private final String courseCategoria;
        private final Integer courseCargaHoraria;
        private final long timestamp;

        public EventInfo(String eventType, Long courseId, String courseTitulo,
                         String courseCategoria, Integer courseCargaHoraria, long timestamp) {
            this.eventType = eventType;
            this.courseId = courseId;
            this.courseTitulo = courseTitulo;
            this.courseCategoria = courseCategoria;
            this.courseCargaHoraria = courseCargaHoraria;
            this.timestamp = timestamp;
        }

        public String getEventType() {
            return eventType;
        }

        public Long getCourseId() {
            return courseId;
        }

        public String getCourseTitulo() {
            return courseTitulo;
        }

        public String getCourseCategoria() {
            return courseCategoria;
        }

        public Integer getCourseCargaHoraria() {
            return courseCargaHoraria;
        }

        public long getTimestamp() {
            return timestamp;
        }
    }
}
