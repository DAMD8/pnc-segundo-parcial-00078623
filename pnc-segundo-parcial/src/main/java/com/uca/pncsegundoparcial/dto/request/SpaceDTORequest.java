package com.uca.pncsegundoparcial.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record SpaceDTORequest(
    Long id,

    @NotNull(message = "El nombre no debe de ser nulo")
    String name,

    String description,

    Enum type,

    @Min(value = 1, message = "La capacidad no debe de ser menor a 1")
    Integer capacity,

    @Min(value = 1, message = "El precio por hora no debe de ser menor a 1")
    BigDecimal pricePerHour,

    Boolean available,
    @Min(value = 0, message = "No puede ser menor a 0")
    Integer floor,

    String amenities
    )
{
}