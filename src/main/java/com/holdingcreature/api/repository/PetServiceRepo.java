package com.holdingcreature.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.holdingcreature.api.model.PetService;

public interface PetServiceRepo extends JpaRepository<PetService, String>{

    public Optional<PetService> getPetServiceByName(String name);

}
