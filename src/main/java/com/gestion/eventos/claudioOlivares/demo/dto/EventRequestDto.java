package com.gestion.eventos.claudioOlivares.demo.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
@Data
public class EventRequestDto {

    @NotBlank(message = "El nombre del evento no puede estar vacío")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String name;

    @NotNull(message = "La fecha del evento no puede ser nula")
    private LocalDate date;

    @NotBlank(message = "La ubicación del evento no puede estar vacía")
    @Size(min = 3, max = 150, message = "La ubicación debe tener entre 3 y 150 caracteres")
    private String location;
}