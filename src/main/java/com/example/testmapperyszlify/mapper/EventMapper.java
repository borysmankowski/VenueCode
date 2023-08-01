package com.example.testmapperyszlify.mapper;

import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.Event;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    public static Event fromDto (CreateEventCommand command){

        return Event.builder()
                .name(command.getName())
                .price(command.getPrice())
                .size(command.getSize())
                .build();
    }
}
