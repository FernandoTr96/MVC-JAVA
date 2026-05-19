package com.hexagonal.habitjournal.habitjournal_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.EntityGraph;
import com.hexagonal.habitjournal.habitjournal_api.model.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface HabitRepository extends JpaRepository<Habit, Long>, JpaSpecificationExecutor<Habit> {

    // ⭐ EJEMPLO SIN PAGINACIÓN (JOIN FETCH)
    @Query("SELECT DISTINCT h FROM Habit h JOIN FETCH h.logEntries")
    List<Habit> findAllWithLogs();

    // ⭐ EJEMPLO CON PAGINACIÓN (ENTITY GRAPH)
    @EntityGraph(attributePaths = "logEntries")
    Page<Habit> findAllWithPagination(Specification<Habit> specFilters, Pageable pageable);
}
