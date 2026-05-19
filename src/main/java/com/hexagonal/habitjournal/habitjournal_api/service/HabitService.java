package com.hexagonal.habitjournal.habitjournal_api.service;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitFiltersDTO;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitRequestDTO;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface HabitService {
    void addNewHabit(HabitRequestDTO requestDTO);
    List<HabitResponseDTO> listHabits();
    Page<HabitResponseDTO> listHabitsWithPagination(HabitFiltersDTO filters);
}
