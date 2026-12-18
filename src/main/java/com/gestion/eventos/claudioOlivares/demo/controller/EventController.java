package com.gestion.eventos.claudioOlivares.demo.controller;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Event;
import com.gestion.eventos.claudioOlivares.demo.dto.EventRequestDto;
import com.gestion.eventos.claudioOlivares.demo.dto.EventResponseDto;
import com.gestion.eventos.claudioOlivares.demo.mapper.IEventMapper;
import com.gestion.eventos.claudioOlivares.demo.service.IEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private  final IEventService eventService;
    private final IEventMapper eventMapper;

    @GetMapping()
    public List<EventResponseDto> getAllEvents() {
        List<Event> events = eventService.findAll();
        return eventMapper.toEventResponseDtoList(events);
    }
    @PostMapping()
    public ResponseEntity<EventResponseDto> createEvent(@Valid @RequestBody EventRequestDto requestDto) {
        Event event = eventMapper.toEntity(requestDto);
        Event savedEvent = eventService.save(event);
        EventResponseDto responseDto = eventMapper.toEventResponseDto(savedEvent);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<EventResponseDto> getEventById(@PathVariable Long id) {
        Event event = eventService.findById(id);
        EventResponseDto responseDto = eventMapper.toEventResponseDto(event);
        return ResponseEntity.ok(responseDto);
    }
    @PutMapping("/{id}")
    public ResponseEntity<EventResponseDto> updateEvent(
            @PathVariable Long id,
            @Valid @RequestBody EventRequestDto requestDto
    ) {
        Event existingEvent = eventService.findById(id);
        existingEvent.setName(requestDto.getName());
        existingEvent.setDate(requestDto.getDate());
        existingEvent.setLocation(requestDto.getLocation());
        Event updatedEvent = eventService.save(existingEvent);
        EventResponseDto responseDto = eventMapper.toEventResponseDto(updatedEvent);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
