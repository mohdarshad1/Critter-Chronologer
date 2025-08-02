package com.udacity.jdnd.critter.controller;

import com.udacity.jdnd.critter.controller.dto.PetDTO;
import com.udacity.jdnd.critter.model.entity.Customer;
import com.udacity.jdnd.critter.model.entity.Pet;
import com.udacity.jdnd.critter.service.CustomerService;
import com.udacity.jdnd.critter.service.PetService;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.websocket.server.PathParam;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Handles web requests related to Pets.
 */
@RestController
@RequestMapping("/pet")
public class PetController {

    @Autowired
    private PetService petService;

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO petDTO) {
        if (petDTO.getOwnerId() == null || petDTO.getOwnerId() <= 0) {
            throw new IllegalArgumentException("Invalid or missing ownerId in request.");
        }

        Customer owner = customerService.findById(petDTO.getOwnerId());

        Pet pet = new Pet();
        BeanUtils.copyProperties(petDTO, pet);
        pet.setOwner(owner);

        Pet savedPet = petService.save(pet);

        // Maintain bidirectional relationship
        if (owner.getPets() == null) {
            owner.setPets(new ArrayList<>());
        }
        owner.getPets().add(savedPet);

        PetDTO result = new PetDTO();
        BeanUtils.copyProperties(savedPet, result);
        result.setOwnerId(owner.getId());

        return result;
    }

    @PostMapping("/{ownerId}")
    public PetDTO savePet(@RequestBody PetDTO petDTO, @PathVariable("ownerId") Long ownerId) {
        petDTO.setOwnerId(ownerId);
        return savePet(petDTO);
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {
        Pet pet = petService.findById(petId);

        PetDTO dto = new PetDTO();
        BeanUtils.copyProperties(pet, dto);
        dto.setOwnerId(pet.getOwner().getId());

        return dto;
    }

    @GetMapping
    public List<PetDTO> getPets(){
        return petService.findAll().stream().map(pet -> {
            PetDTO petDTO = new PetDTO();
            BeanUtils.copyProperties(pet, petDTO);
            petDTO.setOwnerId(pet.getOwner().getId());
            return petDTO;
        }).collect(Collectors.toList());
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable Long ownerId) {
        Customer owner = customerService.findById(ownerId);

        if (owner == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found");
        }

        List<Pet> pets = owner.getPets() != null ? owner.getPets() : Collections.emptyList();

        return pets.stream()
                .map(pet -> {
                    PetDTO dto = new PetDTO();
                    BeanUtils.copyProperties(pet, dto);
                    dto.setOwnerId(ownerId);
                    return dto;
                })
                .collect(Collectors.toList());
    }


}
