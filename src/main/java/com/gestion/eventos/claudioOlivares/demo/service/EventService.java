package com.gestion.eventos.claudioOlivares.demo.service;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Event;
import com.gestion.eventos.claudioOlivares.demo.exception.ResourceNotFoundException;
import com.gestion.eventos.claudioOlivares.demo.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class EventService implements  IEventService{

    private final EventRepository eventRepository;
    @Override
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    @Override
    public Event save(Event event) {
        return eventRepository.save(event);
    }

    @Override
    public Event findById(Long id) {
        return eventRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("evento no encontrado con id: " + id)
        );
    }

    @Override
    public void deleteById(Long id) {
        Event event = this.findById(id);
        eventRepository.delete(event);
    }
}
