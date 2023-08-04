package com.example.testmapperyszlify.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@Data
@Builder
public class CreateEventCommand {

    @NotBlank(message = "Name of the venue cannot be blank")
    @Pattern(regexp = "[A-Z][a-z]{1,19}", message = "Venue name has to match the pattern {regexp}")
    private String name;


    @Pattern(regexp = "^\\d+\\.\\d{2}$", message = "Venue code has to match the pattern {regexp}")
    @NotNull(message = "Price cannot be null!")
    private int price;


    @Pattern(regexp = "^(?:[1-9]|10)$", message = "Number of available seats has to match the pattern {regexp}")
    @NotNull(message = "Number of available seats cannot be blank")
    private int size;

    @NotBlank(message = "Event Date cannot be blank")
    @Future
    private LocalDate date;
}
