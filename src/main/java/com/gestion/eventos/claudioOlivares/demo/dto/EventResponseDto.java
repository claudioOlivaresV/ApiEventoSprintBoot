package com.gestion.eventos.claudioOlivares.demo.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EventResponseDto {
    private Long id;
    private String name;
    private LocalDate date;
    private  String location;
}
