package com.hexagonal.habitjournal.habitjournal_api.service;

import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitFiltersDTO;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitRequestDTO;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public class FakeHabitServiceImpl implements  HabitService {

    @Override
    public void addNewHabit(HabitRequestDTO requestDTO) {
        System.out.println("FakeHabitServiceImpl");
    }

    @Override
    public List<HabitResponseDTO> listHabits() {
        return List.of();
    }

    @Override
    public Page<HabitResponseDTO> listHabitsWithPagination(HabitFiltersDTO filters) {
        return null;
    }
}
