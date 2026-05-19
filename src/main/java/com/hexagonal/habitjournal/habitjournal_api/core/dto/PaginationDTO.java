package com.hexagonal.habitjournal.habitjournal_api.core.dto;
import jakarta.annotation.Nullable;
import lombok.Data;
import java.util.List;

@Data
public class PaginationDTO {
    private int page = 0;
    private int size = 10;
    @Nullable
    private List<String> sorts;
}
