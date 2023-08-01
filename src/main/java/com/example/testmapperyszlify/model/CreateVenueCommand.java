package com.example.testmapperyszlify.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CreateVenueCommand {

//    @NotBlank(message = "Name of the venue cannot be blank")
//    @Pattern(regexp = "[A-Z][a-z]{1,19}", message = "Venue name has to match the pattern {regexp}")
    private String name;

//    @NotBlank(message = "Venue code cannot be blank")
//    @Pattern(regexp = "[1,29]", message = "Venue code has to match the pattern {regexp}")
    private int code;

//    @NotBlank(message = "Number of available seats cannot be blank")
//    @Pattern(regexp = "^(?:[1-9]|10)$", message = "Number of available seats has to match the pattern {regexp}")
    private int availableSeats;
}
