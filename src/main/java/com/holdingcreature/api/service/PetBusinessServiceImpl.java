package com.holdingcreature.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.PetBusinessInfoEdit;
import com.holdingcreature.api.exception.NotFoundException;
import com.holdingcreature.api.model.PetBusiness;
import com.holdingcreature.api.repository.PetBusinessRepository;

@Service
public class PetBusinessServiceImpl  implements PetBusinessService{
	
	@Autowired
	PetBusinessRepository petBusinessRepository;

	@Override
	@Transactional(readOnly = true)
	public PetBusiness getPetBusinessById(String id) {

		if (petBusinessRepository.existsById(id)) {
			return petBusinessRepository.findById(id).get();
		} else
			throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
					String.format(ErrorCode.NOT_FOUND.getMessage(), "PetBusinessId"));
	}

	@Override
	public Page<PetBusiness> getPetBusiness(int pageNumber, int perPage, Map<String, String> sortingParameters) {

		List<Sort.Order> sortOrders = new ArrayList<Sort.Order>();
		for (Map.Entry<String, String> pair : sortingParameters.entrySet()) {
			if (pair.getValue().equalsIgnoreCase("asc") || pair.getValue().equalsIgnoreCase("desc")) {
				Sort.Order sortOrder = new Sort.Order(
						pair.getValue().equalsIgnoreCase("asc") ? Direction.ASC : Direction.DESC, pair.getKey());
				sortOrders.add(sortOrder);
			}
		}
		Pageable pageable = null;
		if (!sortOrders.isEmpty()) {
			Sort sort = Sort.by(sortOrders);
			pageable = PageRequest.of(pageNumber, perPage, sort);
		} else {
			Sort.Order sortOrder = new Sort.Order(Direction.ASC, "name");
			sortOrders.add(sortOrder);
			Sort sort = Sort.by(sortOrders);
			pageable = PageRequest.of(pageNumber, perPage, sort);
		}
		return petBusinessRepository.findAll(pageable);

	}

	@Override
	public PetBusiness verifyPetBusiness(String id, String verifiedBy) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean existById(String petBusinressId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public PetBusiness updatePetBusinessInfo(String petBusinessId, PetBusinessInfoEdit PetBusinessInfoEdit) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Page<PetBusiness> getNearbyPetBusinessFromUser(int pageNumber, int perpage, String latiude, String longitude,
			String radius) {
		// TODO Auto-generated method stub
		return null;
	}

}
