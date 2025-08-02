package com.udacity.jdnd.critter.controller.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import com.udacity.jdnd.critter.controller.dto.EmployeeSkill;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents the form that schedule request and response data takes. Does not map
 * to the database directly.
 */
public class ScheduleDTO {
    private long id;
    @Getter
    @Setter
    private List<Long> employeeIds;
    @Setter
    @Getter
    private List<Long> petIds;
    @Setter
    @Getter
    private LocalDate date;
    @Setter
    @Getter
    private Set<EmployeeSkill> activities;

}
