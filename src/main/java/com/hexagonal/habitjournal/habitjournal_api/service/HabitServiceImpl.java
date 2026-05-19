package com.hexagonal.habitjournal.habitjournal_api.service;

import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitFiltersDTO;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitResponseDTO;
import com.hexagonal.habitjournal.habitjournal_api.core.dto.FilterFieldValueDTO;
import com.hexagonal.habitjournal.habitjournal_api.core.enums.FilterOperator;
import com.hexagonal.habitjournal.habitjournal_api.core.helpers.QueryBuilder;
import com.hexagonal.habitjournal.habitjournal_api.model.Habit;
import com.hexagonal.habitjournal.habitjournal_api.model.LogEntry;
import com.hexagonal.habitjournal.habitjournal_api.repository.HabitRepository;
import com.hexagonal.habitjournal.habitjournal_api.controller.dto.HabitRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Primary;

import java.util.List;

@Service
@Primary
@RequiredArgsConstructor
public class HabitServiceImpl implements HabitService {

    private final HabitRepository habitRepository;

    @Override
    public void addNewHabit(HabitRequestDTO requestDTO){
        if(requestDTO.getName() == null || requestDTO.getName().trim().isEmpty()){
            throw new Error("Error: El nombre del habito es requerido");
        }
        System.out.println("Servicio: Mapeando de DTO a Habit");
        Habit newHabit = new Habit();
        newHabit.setName(requestDTO.getName());
        habitRepository.save(newHabit);
        System.out.println("Servicio: Habito agregado");
    }

    @Override
    public List<HabitResponseDTO> listHabits() {
        List<Habit> habits = habitRepository.findAllWithLogs();
        return habits.stream().map(habit -> HabitResponseDTO.builder()
                .id(habit.getId())
                .name(habit.getName())
                .logs(habit.getLogEntries().stream().map(LogEntry::getEntryDate).toList())
                .build()
        ).toList();
    }

    @Override
    public Page<HabitResponseDTO> listHabitsWithPagination(HabitFiltersDTO filters) {
        Specification<Habit> entityFilters = QueryBuilder.buildFilters(List.of(
            new FilterFieldValueDTO("name", FilterOperator.LIKE, filters.getHabitName())
        ));
        Pageable pagination = QueryBuilder.buildPagination(filters);
        Page<Habit> habits = habitRepository.findAllWithPagination(entityFilters, pagination);
        return habits.map(habit -> HabitResponseDTO.builder()
            .id(habit.getId())
            .name(habit.getName())
            .logs(habit.getLogEntries().stream().map(LogEntry::getEntryDate).toList())
            .build()
        );
    }
}
