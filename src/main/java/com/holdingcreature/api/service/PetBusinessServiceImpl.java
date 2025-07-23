package com.holdingcreature.api.service;

import java.util.Map;

import org.springframework.data.domain.Page;

import com.holdingcreature.api.dto.PetBusinessInfoEdit;
import com.holdingcreature.api.model.PetBusiness;

public class PetBusinessServiceImpl  implements PetBusinessService{

	@Override
	public PetBusiness getPetBusinessById(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Page<PetBusiness> getPetBusiness(int pageNumber, int perPage, Map<String, String> sortingParameters) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PetBusiness verify(String id, String verifiedBy) {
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
