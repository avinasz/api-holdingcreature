package com.holdingcreature.api.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import com.holdingcreature.api.dto.PetBusinessInfoEdit;
import com.holdingcreature.api.model.PetBusiness;



public interface PetBusinessService {


	public PetBusiness getPetBusinessById(String id);

	public Page<PetBusiness> getPetBusiness(int pageNumber, int perPage, Map<String, String> sortingParameters);

	public PetBusiness verifyPetBusiness(String id, String verifiedBy);

	public boolean existById(String petBusinressId);







	public PetBusiness updatePetBusinessInfo(String petBusinessId, PetBusinessInfoEdit PetBusinessInfoEdit);



	public Page<PetBusiness> getNearbyPetBusinessFromUser(int pageNumber,int perpage,String latiude, String longitude, String radius);



}
