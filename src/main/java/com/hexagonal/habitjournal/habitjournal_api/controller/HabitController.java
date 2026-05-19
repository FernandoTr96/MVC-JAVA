package com.hexagonal.habitjournal.habitjournal_api.controller;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitFiltersDTO;
import com.hexagonal.habitjournal.habitjournal_api.service.HabitService;

import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitRequestDTO;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/habits")
public class HabitController {

    private final HabitService habitService;

    @PostMapping
    public void createHabit(@RequestBody HabitRequestDTO habitRequestDTO){
        habitService.addNewHabit(habitRequestDTO);
    }

    @GetMapping
    public List<HabitResponseDTO> listHabits(){
        return habitService.listHabits();
    }

    @GetMapping
    public Page<HabitResponseDTO> listHabitsWithPagination(@ModelAttribute HabitFiltersDTO query){
        return habitService.listHabitsWithPagination(query);
    }
}

