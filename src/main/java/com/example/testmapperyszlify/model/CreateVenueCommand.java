package com.example.testmapperyszlify.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CreateVenueCommand {

    @NotBlank(message = "Name of the venue cannot be blank")
    @Pattern(regexp = "[A-Z][a-z]{1,19}", message = "Venue name has to match the pattern {regexp}")
    private String name;

    @Positive(message = "Number of venue code has to be a positive number")
    private int code;

    @Positive(message = "Number of available seats has to be a positive number")
    private int availableSeats;
}
