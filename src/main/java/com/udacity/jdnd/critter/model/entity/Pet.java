package com.udacity.jdnd.critter.model.entity;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import com.udacity.jdnd.critter.controller.dto.PetType;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@Entity
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Nationalized
    @Column(length = 500)
    private String name;

    @Enumerated(EnumType.STRING)
    private PetType type;

    private LocalDate birthDate;

    @Column(length = 500)
    private String notes;

    @ManyToOne
    private Customer owner;

    @ManyToMany(mappedBy = "pets")
    private List<Schedule> schedules;

}
