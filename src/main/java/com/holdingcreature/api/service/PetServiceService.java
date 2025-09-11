package com.holdingcreature.api.service;

import java.util.Map;

import org.springframework.data.domain.Page;

import com.holdingcreature.api.dto.PetServiceAddDto;
import com.holdingcreature.api.model.PetService;

public interface PetServiceService {

	public Page<PetService> getPetServices(int pageNumber, int perPage, Map<String, String> sortingParameters);


	
	
	public PetService savePetService(PetServiceAddDto petServiceAddDto);
	public PetService updatePetService(PetService petService);
	public PetService getPetServiceById(String id);
	public void deletePetService(String id);

}
