package com.udacity.jdnd.critter.controller;

import com.udacity.jdnd.critter.controller.dto.ScheduleDTO;
import com.udacity.jdnd.critter.model.entity.Employee;
import com.udacity.jdnd.critter.model.entity.Pet;
import com.udacity.jdnd.critter.model.entity.Schedule;
import com.udacity.jdnd.critter.service.CustomerService;
import com.udacity.jdnd.critter.service.EmployeeService;
import com.udacity.jdnd.critter.service.PetService;
import com.udacity.jdnd.critter.service.ScheduleService;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Handles web requests related to Schedules.
 */
@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private PetService petService;

    @Autowired
    private ScheduleService scheduleService;

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO scheduleDTO) {
        List<Employee> employees = employeeService.findByIdIn(scheduleDTO.getEmployeeIds());
        List<Pet> pets = petService.findAllById(scheduleDTO.getPetIds());

        Schedule schedule = new Schedule();

        BeanUtils.copyProperties(scheduleDTO, schedule);
        schedule.setEmployees(employees);
        schedule.setPets(pets);

        Schedule savedSchedule = scheduleService.save(schedule);

        employees.stream().forEach(employee -> {
            if(employee.getSchedules() == null)
                employee.setSchedules(new ArrayList<>());

            employee.getSchedules().add(savedSchedule);
        });

        pets.stream().forEach(pet -> {
            if(pet.getSchedules() == null)
                pet.setSchedules(new ArrayList<>());

            pet.getSchedules().add(savedSchedule);
        });


        return scheduleDTO;
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {
        List<Schedule> schedules = scheduleService.findAll();

        return convertToDto(schedules);

    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable long petId) {

        List<Schedule> schedules = petService.findById(petId).getSchedules();
        return convertToDto(schedules);
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable long employeeId) {
        Employee employee = employeeService.findById(employeeId);
        if(employee.getSchedules() == null)
            return null;

        List<Schedule> schedules = employee.getSchedules();
        return convertToDto(schedules);
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable long customerId) {
        List<Pet> customerPets = customerService.findById(customerId).getPets();

        Set<Schedule> uniqueSchedules = customerPets.stream()
                .filter(pet -> pet.getSchedules() != null)
                .flatMap(pet -> pet.getSchedules().stream())
                .collect(Collectors.toSet());

        return convertToDto(new ArrayList<>(uniqueSchedules));
    }

    private List<ScheduleDTO> convertToDto(List<Schedule> schedules) {
        return schedules.stream().map(schedule -> {
            ScheduleDTO dto = new ScheduleDTO();
            BeanUtils.copyProperties(schedule, dto);

            dto.setEmployeeIds(
                    schedule.getEmployees().stream()
                            .map(Employee::getId)
                            .collect(Collectors.toList())
            );

            dto.setPetIds(
                    schedule.getPets().stream()
                            .map(Pet::getId)
                            .collect(Collectors.toList())
            );

            return dto;
        }).collect(Collectors.toList());
    }
}
