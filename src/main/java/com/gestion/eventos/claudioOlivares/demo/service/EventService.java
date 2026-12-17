package com.gestion.eventos.claudioOlivares.demo.service;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Event;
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
}
