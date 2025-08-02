package com.udacity.jdnd.critter.service;

import com.udacity.jdnd.critter.exception.ResourceNotFoundException;
import com.udacity.jdnd.critter.model.entity.Pet;
import com.udacity.jdnd.critter.model.repository.PetRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.Arrays;
import java.util.List;

@Service
@Transactional
public class PetService {

    @Autowired
    private PetRepository petRepository;

    public Pet findById(long id) {
        return petRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pet not found for given ID : " + id));
    }

    public Pet save(Pet pet) {
        return petRepository.save(pet);
    }

    public List<Pet> findAllById(List<Long> petIds) {
        return petRepository.findAllById(petIds);
    }

    public List<Pet> findAll() {
        return petRepository.findAll();
    }
}
