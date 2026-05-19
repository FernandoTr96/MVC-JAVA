package com.hexagonal.habitjournal.habitjournal_api.controller.dto;

import com.hexagonal.habitjournal.habitjournal_api.core.dto.FilterFieldValueDTO;
import com.hexagonal.habitjournal.habitjournal_api.core.enums.FilterOperator;
import jakarta.annotation.Nullable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.hexagonal.habitjournal.habitjournal_api.core.dto.PaginationDTO;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class HabitFiltersDTO extends PaginationDTO {

    @Nullable
    private String habitName;
}
