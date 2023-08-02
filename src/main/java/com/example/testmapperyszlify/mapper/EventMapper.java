package com.example.testmapperyszlify.mapper;

import com.example.testmapperyszlify.model.CreateEventCommand;
import com.example.testmapperyszlify.model.Event;
import com.example.testmapperyszlify.model.EventDto;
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

    public static EventDto toDto(Event event) {
        return EventDto.builder()
                .id(event.getId())
                .name(event.getName())
                .price(event.getPrice())
                .build();
    }
}
