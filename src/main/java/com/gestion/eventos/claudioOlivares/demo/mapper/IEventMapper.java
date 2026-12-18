package com.gestion.eventos.claudioOlivares.demo.mapper;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Event;
import com.gestion.eventos.claudioOlivares.demo.dto.EventRequestDto;
import com.gestion.eventos.claudioOlivares.demo.dto.EventResponseDto;

import java.util.List;


public interface IEventMapper {
    Event toEntity(EventRequestDto eventRequestDto);
    List<EventResponseDto> toEventResponseDtoList(List<Event> events);
    EventResponseDto toEventResponseDto(Event event);
    void deleteById(Long id);
}
