package com.gestion.eventos.claudioOlivares.demo.mapper;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Event;
import com.gestion.eventos.claudioOlivares.demo.dto.EventRequestDto;
import com.gestion.eventos.claudioOlivares.demo.dto.EventResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EventMapperImpl implements IEventMapper {
    @Override
    public EventResponseDto toEventResponseDto(Event event) {

        EventResponseDto dto = new EventResponseDto();

        dto.setId(event.getId());
        dto.setName(event.getName());
        dto.setDate(event.getDate());
        dto.setLocation(event.getLocation());

        return dto;
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public List<EventResponseDto> toEventResponseDtoList(List<Event> events) {

        return events.stream()
                .map(this::toEventResponseDto)
                .toList();
    }
    @Override
    public Event toEntity(EventRequestDto eventRequestDto) {

        Event event = new Event();

        event.setName(eventRequestDto.getName());
        event.setDate(eventRequestDto.getDate());
        event.setLocation(eventRequestDto.getLocation());

        return event;
    }
}