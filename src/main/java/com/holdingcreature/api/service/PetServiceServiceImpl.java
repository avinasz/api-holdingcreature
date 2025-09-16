package com.holdingcreature.api.service;

import java.time.LocalDateTime;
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
import org.springframework.transaction.annotation.Transactional;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.PetServiceAddByPetBusinessDto;
import com.holdingcreature.api.dto.PetServiceAddDto;
import com.holdingcreature.api.dto.PetServiceEditDto;
import com.holdingcreature.api.exception.DuplicateValueException;
import com.holdingcreature.api.exception.NotFoundException;
import com.holdingcreature.api.model.PetBusiness;
import com.holdingcreature.api.model.PetService;
import com.holdingcreature.api.repository.PetBusinessRepository;
import com.holdingcreature.api.repository.PetServiceRepo;
import com.holdingcreature.api.util.MiscUtil;

@Service
public class PetServiceServiceImpl implements PetServiceService {

	@Autowired
	PetServiceRepo petServiceRepo;

	@Autowired
	MiscUtil miscUtil;

	@Autowired
	PetBusinessService petBusinessService;

	@Autowired
	PetBusinessRepository petBusinessRepository;

	@Override
	public Page<PetService> getPetServices(int pageNumber, int perPage, Map<String, String> sortingParameters) {

		List<Sort.Order> sortOrders = new ArrayList<Sort.Order>();
		for (Map.Entry<String, String> pair : sortingParameters.entrySet()) {
			if (pair.getValue().equalsIgnoreCase("asc") || pair.getValue().equalsIgnoreCase("desc")) {
				Sort.Order sortOrder = new Sort.Order(
						pair.getValue().equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC,
						pair.getKey());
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
			PetService petServiceToBeAdded = new PetService();
			petServiceToBeAdded.setId(miscUtil.generateId());
			petServiceToBeAdded.setName(petServiceAddDto.getName());
			petServiceToBeAdded.setDescription(petServiceAddDto.getDescription());
			petServiceToBeAdded.setNotes("isAdminCreated");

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

	@Transactional
	@Override
	public List<PetService> addPetServiceByPetBusiness(PetServiceAddByPetBusinessDto petServiceAddByPetBusinessDto) {
		List<PetService> petServices = new ArrayList<>();
		System.out.println("INSIDE..................PETSERVICE SERVICE IMPL....addPetServiceByPetBusiness() METHOD");
		for (int i = 0; i < petServiceAddByPetBusinessDto.getPetServiceId().size(); i++) {
			PetService petService = new PetService();
			petService.setId(miscUtil.generateId());
			petService.setDescription(
					getPetServiceById(petServiceAddByPetBusinessDto.getPetServiceId().get(i)).getDescription());
			petService.setName(getPetServiceById(petServiceAddByPetBusinessDto.getPetServiceId().get(i)).getName());
			petService.setPetBusiness(
					petBusinessService.getPetBusinessById(petServiceAddByPetBusinessDto.getPetBusinessId()));
			petServiceRepo.save(petService);
			petServices.add(petService);
		}

		return petServices;
	}

	@Transactional
	@Override
	public PetService editPetServiceByPetBusiness(PetServiceEditDto petServiceEditDto) {
		// PetService petServiceEntity =getPetServiceById(petServiceEditDto.getId());

		Optional<PetService> petServiceEntity = petServiceRepo.findById(petServiceEditDto.getId());
		if (petServiceEntity.isPresent()) {
			petServiceEntity.get().setDescription(petServiceEditDto.getDescription());
			petServiceEntity.get().setDuration(petServiceEditDto.getDuration());
			// petServiceEntity.get().setName(petServiceEditDto.getName());
//			petServiceEntity.get().setNotes(petServiceEditDto.getNotes());
			petServiceEntity.get().setPrice(petServiceEditDto.getPrice());

			return petServiceEntity.get();
		} else {

			throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
					String.format(ErrorCode.NOT_FOUND.getMessage(), "petBusinessId"));
		}

	}

	@Override
	public List<PetService> getPetServicesByServiceNameSortedByPrice(String serviceName) {

		return petServiceRepo.findByNameOrderByPriceAsc(serviceName);
	}

}
