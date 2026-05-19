package com.hexagonal.habitjournal.habitjournal_api.core.dto;

import com.hexagonal.habitjournal.habitjournal_api.core.enums.FilterOperator;
import lombok.Data;

@Data
public class FilterFieldValueDTO {
    private final String entityField;  // nombre del campo en la entidad
    private final FilterOperator operator;    // LIKE, EQUAL, GTE, LTE
    private final Object value;         // valor dinámico del filtro
}
