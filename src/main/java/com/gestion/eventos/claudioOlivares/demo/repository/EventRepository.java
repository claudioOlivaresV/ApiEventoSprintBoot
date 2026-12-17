package com.gestion.eventos.claudioOlivares.demo.repository;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
