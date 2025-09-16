package com.holdingcreature.api.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.constant.EventType;
import com.holdingcreature.api.dto.AboutUsContentAddDto;
import com.holdingcreature.api.dto.AboutUsContentRequestDto;
import com.holdingcreature.api.dto.ApiResponse;
import com.holdingcreature.api.dto.PetBusinessInfoEdit;
import com.holdingcreature.api.dto.PetBusinessVerifyRequestDto;
import com.holdingcreature.api.dto.PetServiceAddByPetBusinessDto;
import com.holdingcreature.api.dto.PetServiceEditDto;
import com.holdingcreature.api.dto.PetServiceResponseDto;
import com.holdingcreature.api.mapper.ContentMapper;
import com.holdingcreature.api.mapper.PetBusinessMapper;
import com.holdingcreature.api.mapper.PetServiceMapper;
import com.holdingcreature.api.model.Content;
import com.holdingcreature.api.model.Event;
import com.holdingcreature.api.model.Notification;
import com.holdingcreature.api.model.PetBusiness;
import com.holdingcreature.api.model.PetService;
import com.holdingcreature.api.service.ContentService;
import com.holdingcreature.api.service.PetBusinessService;
import com.holdingcreature.api.service.PetServiceService;
import com.holdingcreature.api.util.Urls;

@RestController
public class PetBusinessController {

	@Autowired
	private PetBusinessService petBusinessService;

	@Autowired
	PetBusinessMapper petBusinessMapper;

	@Autowired
	ContentService contentService;

	@Autowired
	PetServiceService petServiceService;
	
	@Autowired
	PetServiceMapper petServiceMapper;

	private static <T> Collector<T, ?, T> toSingleton() {
		return Collectors.collectingAndThen(Collectors.toList(), list -> {
			if (list.size() != 1) {
				throw new IllegalStateException();
			}
			return list.get(0);
		});
	}

	@GetMapping(Urls.PETBUSINESSESS_READ)
	public ResponseEntity<ApiResponse<?>> getPetBusinessUser(@PathVariable int pageNumber, @PathVariable int perPage,
			@RequestParam(required = false) Map<String, String> sortiNgParamerers, Model model) {
		Page<PetBusiness> petBusinessPage = petBusinessService.getPetBusiness(pageNumber - 1, perPage,
				sortiNgParamerers);
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
				petBusinessPage.getContent().stream()
						.map(petBusiness -> petBusinessMapper.petBusinessToPetBusinessResponseDto(petBusiness))
						.collect(Collectors.toList())));

	}

	@PutMapping(Urls.PETBUSINESS_VERIFY)
	public ResponseEntity<ApiResponse<?>> verifyPetBusiness(@PathVariable String petBusinessId,
			@Valid @RequestBody PetBusinessVerifyRequestDto petBusinessVerifyRequestDto) {
		System.out.println("petBusinessId" + petBusinessId);
		PetBusiness updatedPetBusiness = petBusinessService.verifyPetBusiness(petBusinessId,
				petBusinessVerifyRequestDto.getVerifiedBy());
		Event petBusinessVerificationEvent = updatedPetBusiness.getEvents().stream()
				.filter(event -> event.getEventType().equalsIgnoreCase(EventType.PETBUSINESS_VERIFICATION.name()))
				.collect(toSingleton());
		List<Notification> notificationsToSend = petBusinessVerificationEvent.getNotifications().stream()
				.filter(notification -> notification.getReceiver().equals(updatedPetBusiness.getUser()))
				.collect(Collectors.toList());
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
				petBusinessMapper.getPetBusinessVerificationResponse(updatedPetBusiness, notificationsToSend)));
	}

	@GetMapping(Urls.PETBUSINESS_READ)
	public ResponseEntity<ApiResponse<?>> readPetBusinessRead(@PathVariable String petBusinessId) {
		PetBusiness petBusiness = petBusinessService.getPetBusinessById(petBusinessId);
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
				petBusinessMapper.petBusinessToPetBusinessResponseDto(petBusiness)));

	}

	@GetMapping(value = Urls.PETBUSINESS_CONTENT_READ, produces = "application/json")
	public ResponseEntity<ApiResponse<?>> getPetBusinessAboutPage(@PathVariable String petBusinessId,
			@PathVariable String contentType) {
		if (contentType.trim().equalsIgnoreCase("all")) {
			List<Content> content = contentService.getAboutDetails(petBusinessId);
			return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
					ContentMapper.INSTANCE.contentListToContentDtoList(content)));
		} else {
			Content content = contentService.getAboutDetailsByType(petBusinessId, contentType);
			return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
					ContentMapper.INSTANCE.contentToContentDto(content)));
		}
	}

	@PostMapping(value = Urls.PETBUSINESS_CONTENT_ADD, produces = "application/json")
	public ResponseEntity<ApiResponse<?>> addPetBusinessAboutUsPageContents(@PathVariable String petBusinessId,
			@PathVariable(required = true) String contentType,
			@Valid @RequestBody AboutUsContentAddDto aboutUsContentAddDto) {
		Content content = contentService.saveAboutUsContent(petBusinessId, contentType, aboutUsContentAddDto);
		return ResponseEntity.ok(
				ApiResponse.forSuccess(ErrorCode.OK.getCode(), ContentMapper.INSTANCE.contentToContentDto(content)));

	}

	@PutMapping(value = Urls.PETBUSINESS_CONTENT_UPDATE, produces = "application/json")
	public ResponseEntity<ApiResponse<?>> editPetBusinessAboutContent(
			@PathVariable(name = "contentId") String contentId, @Valid @RequestBody AboutUsContentRequestDto content) {
		Content contentObj = contentService.updateContent(contentId, content);
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
				ContentMapper.INSTANCE.contentToAboutUsContentUpdateDto(contentObj)));
	}

	@PutMapping(Urls.PETBUSINESS_OFFICIAL_INFO_EDIT)
	public ResponseEntity<ApiResponse<?>> updatePetBusinessInfo(@PathVariable String petBusinessId,
			@RequestBody PetBusinessInfoEdit petBusinessInfoEdit) {
		PetBusiness petBusiness = petBusinessService.updatePetBusinessInfo(petBusinessId, petBusinessInfoEdit);
		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(),
				petBusinessMapper.petBusinessToPetBusinessResponseDto(petBusiness)));
	}

	@PostMapping(Urls.PETBUSINESS_ADD_PET_SERVICE)
	public ResponseEntity<ApiResponse<?>> addPetServiceByPetBusiness(
			@Valid @RequestBody PetServiceAddByPetBusinessDto PetServiceAddByPetBusinessDto) {

		List<PetService> petServices = petServiceService.addPetServiceByPetBusiness(PetServiceAddByPetBusinessDto);

		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(), petServiceMapper.petServiceListToPetServiceListResponseDto(petServices)));

	}
	

	@PostMapping(Urls.PETBUSINESS_EDIT_PET_SERVICE)
	public ResponseEntity<ApiResponse<?>> editPetServiceByPetBusiness(
			@Valid @RequestBody PetServiceEditDto PetServiceEditByPetBusinessDto) {

		PetService petService = petServiceService.editPetServiceByPetBusiness(PetServiceEditByPetBusinessDto);

		return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(), petServiceMapper.petServiceToPetServiceResponseDto(petService)));

	}

}
