package com.guxing.model.Dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class TestDto {

    public TestDto() {
        this.testChildNull = new ArrayList<>();
    }

    private Integer interId;

    private Integer interIdNull;

    private Long longId;

    private Long longIdNull;

    private String str;

    private String strNull;

    private Boolean bool;

    private Boolean boolNull;

    private BigDecimal bigDecimal;

    private BigDecimal bigDecimalNull;

    private List<TestChildDto> testChildNull;

    private LocalDateTime localDateTime;

    private LocalDateTime localDateTimeNull;

    private LocalDate localDate;

    private LocalDate localDateNull;
}
