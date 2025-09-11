package com.holdingcreature.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.PetServiceAddDto;
import com.holdingcreature.api.exception.DuplicateValueException;
import com.holdingcreature.api.exception.NotFoundException;
import com.holdingcreature.api.model.PetService;
import com.holdingcreature.api.repository.PetServiceRepo;
import com.holdingcreature.api.util.MiscUtil;

@Service
public class PetServiceServiceImpl implements PetServiceService {

	@Autowired
	PetServiceRepo petServiceRepo;
	
	@Autowired
	MiscUtil miscUtil;

	@Override
	public Page<PetService> getPetServices(int pageNumber, int perPage, Map<String, String> sortingParameters) {

		List<Sort.Order> sortOrders = new ArrayList<Sort.Order>();
		for (Map.Entry<String, String> pair : sortingParameters.entrySet()) {
			if (pair.getValue().equalsIgnoreCase("asc") || pair.getValue().equalsIgnoreCase("desc")) {
				Sort.Order sortOrder = new Sort.Order(
						pair.getValue().equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC, pair.getKey());
				sortOrders.add(sortOrder);
			}
		}
		Pageable pageable = null;
		if (!sortOrders.isEmpty()) {
			Sort sort = Sort.by(sortOrders);
			pageable = PageRequest.of(pageNumber, perPage, sort);
		} else {
			Sort.Order sortOrder = new Sort.Order(Sort.Direction.ASC, "name");
			sortOrders.add(sortOrder);
			Sort sort = Sort.by(sortOrders);
			pageable = PageRequest.of(pageNumber, perPage, sort);
		}
		return petServiceRepo.findAll(pageable);
	
	}

	@Override
	
	public PetService savePetService(PetServiceAddDto petServiceAddDto) {
		if (!petServiceRepo.getPetServiceByName(petServiceAddDto.getName()).isPresent()) {
			PetService petServiceToBeAdded=new PetService();
			petServiceToBeAdded.setId(miscUtil.generateId());
			petServiceToBeAdded.setName(petServiceAddDto.getName());
			petServiceToBeAdded.setDescription(petServiceAddDto.getDescription());
			
			return petServiceRepo.save(petServiceToBeAdded);
		}

		throw new DuplicateValueException(ErrorCode.ALREADY_EXISTS.getCode(), ErrorCode.ALREADY_EXISTS.name(),
				String.format(ErrorCode.ALREADY_EXISTS.getMessage(), "Name"));
	}

	@Override
	public PetService updatePetService(PetService petService) {

		if (petServiceRepo.findById(petService.getId()).isPresent()) {
			return petServiceRepo.save(petService);
		}
		throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
				String.format(ErrorCode.NOT_FOUND.getMessage(), "petServiceId"));

	
	}

	@Override
	public PetService getPetServiceById(String id) {
		Optional<PetService> petService = petServiceRepo.findById(id);
		return petService.orElse(null);
	}

	@Override
	public void deletePetService(String id) {
		petServiceRepo.deleteById(id);
		}

	
}
