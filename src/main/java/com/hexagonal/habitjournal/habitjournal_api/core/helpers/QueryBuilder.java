package com.hexagonal.habitjournal.habitjournal_api.core.helpers;
import com.hexagonal.habitjournal.habitjournal_api.core.dto.FilterFieldValueDTO;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import com.hexagonal.habitjournal.habitjournal_api.core.dto.PaginationDTO;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class QueryBuilder {

    public static Pageable buildPagination(PaginationDTO filters){
        Sort sort = buildSort(filters.getSorts());
        return PageRequest.of(
            filters.getPage(),
            filters.getSize(),
            sort
        );
    }

    private static Sort buildSort(List<String> sorts){

        if(sorts == null || sorts.isEmpty()){
            return Sort.unsorted(); // orden estable
        }

        List<Sort.Order> orders = new ArrayList<>();

        for(String s : sorts){

            String[] parts = s.split(",");

            String field = parts[0];
            String direction = parts.length > 1 ? parts[1] : "asc";

            orders.add(
                    new Sort.Order(
                        direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC,
                        field
                    )
            );
        }

        return Sort.by(orders);
    }

    public static <T> Specification<T> buildFilters(List<FilterFieldValueDTO> searchCriteria) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            for (FilterFieldValueDTO filter : searchCriteria) {

                Object value = filter.getValue();
                if (value == null) continue;

                Path<? extends Number> column = root.get(filter.getEntityField());

                switch (filter.getOperator()) {
                    case LIKE -> {
                        Path<String> stringPath = root.get(filter.getEntityField());
                        predicates.add(cb.like(cb.lower(stringPath), "%" + value.toString().toLowerCase() + "%"));
                    }
                    case EQUAL -> {
                        predicates.add(cb.equal(column, value));
                    }
                    case GTE -> {
                        switch (value) {
                            case Number n -> predicates.add(cb.ge(column, n));
                            case LocalDate ld -> predicates.add(cb.greaterThanOrEqualTo(column.as(LocalDate.class), ld));
                            case LocalDateTime ldt -> predicates.add(cb.greaterThanOrEqualTo(column.as(LocalDateTime.class), ldt));
                            case Date d -> predicates.add(cb.greaterThanOrEqualTo(column.as(Date.class), d));
                            default -> {}
                        }
                    }
                    case LTE -> {
                        switch (value) {
                            case Number n -> predicates.add(cb.le(column, n));
                            case LocalDate ld -> predicates.add(cb.lessThanOrEqualTo(column.as(LocalDate.class), ld));
                            case LocalDateTime ldt -> predicates.add(cb.lessThanOrEqualTo(column.as(LocalDateTime.class), ldt));
                            case Date d -> predicates.add(cb.lessThanOrEqualTo(column.as(Date.class), d));
                            default -> {}
                        }
                    }
                }
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

}
