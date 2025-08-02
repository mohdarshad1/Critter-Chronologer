package com.udacity.jdnd.critter.service;

import com.udacity.jdnd.critter.controller.dto.ScheduleDTO;
import com.udacity.jdnd.critter.model.entity.Schedule;
import com.udacity.jdnd.critter.model.repository.ScheduleRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
@Transactional
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    public Schedule save(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    public List<Schedule> findAll() {
        return scheduleRepository.findAll();
    }

}
