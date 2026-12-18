package com.gestion.eventos.claudioOlivares.demo.service;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Event;

import java.util.List;

public interface IEventService {
    List<Event> findAll();
    Event save(Event event);
    Event findById(Long id);
    void deleteById(Long id);
}
