package com.hexagonal.habitjournal.habitjournal_api.controller.dto;

import lombok.Data;
import lombok.Builder;

import java.util.List;
import java.time.LocalDateTime;

@Data
@Builder
public class HabitResponseDTO {

    private Long id;
    private String name;
    private List<LocalDateTime> logs;

}
