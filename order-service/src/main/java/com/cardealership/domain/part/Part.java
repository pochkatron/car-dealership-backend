package com.cardealership.domain.part;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Part {

    private Long id;

    private String name;

    private BigDecimal price;

    private Set<Long> compatibleCarModelIds;
}