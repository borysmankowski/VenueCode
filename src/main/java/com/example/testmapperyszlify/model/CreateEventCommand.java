package com.example.testmapperyszlify.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.aspectj.apache.bcel.ExceptionConstants;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@Data
@Builder
public class CreateEventCommand {

    @NotBlank(message = "Name of the venue cannot be blank")
    @Pattern(regexp = "[A-Z][a-z]{1,19}", message = "Event name has to match the pattern {regexp}")
    private String name;


    @Positive(message = "Price has to be a positive number")
    private int price;


    @Positive(message = "Number of available seats cannot be blank")
    private int size;

    @NotNull(message = "Date cannot be null")
    @Future
    private LocalDate date;
}
