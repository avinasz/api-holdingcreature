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
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.constant.EventType;
import com.holdingcreature.api.dto.PetBusinessInfoEdit;
import com.holdingcreature.api.exception.NotFoundException;
import com.holdingcreature.api.model.Event;
import com.holdingcreature.api.model.Notification;
import com.holdingcreature.api.model.PetBusiness;
import com.holdingcreature.api.model.User;
import com.holdingcreature.api.repository.PetBusinessRepository;
import com.holdingcreature.api.repository.UserRepository;
import com.holdingcreature.api.util.MiscUtil;



@Service
public class PetBusinessServiceImpl  implements PetBusinessService{
	
	@Autowired
	PetBusinessRepository petBusinessRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	MiscUtil misUtil;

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
	@Transactional
	public PetBusiness verifyPetBusiness(String id, String verifiedBy) {
		Optional<PetBusiness> petBusiness = petBusinessRepository.findById(id);
		if (petBusiness.isPresent()) {
			if (petBusiness.get().isVerified()) {
				throw new com.holdingcreature.api.exception.IllegalAttemptException(ErrorCode.ALREADY_VERIFIED.getCode(),
						ErrorCode.ALREADY_VERIFIED.name(), ErrorCode.ALREADY_VERIFIED.getMessage());
			}
			PetBusiness petBusinessToBeUpdated = petBusiness.get();
			petBusinessToBeUpdated.setVerified(true);
			Event event = getEvent(petBusinessToBeUpdated, verifiedBy);
			Notification notification = getNotification(event, petBusinessToBeUpdated.getUser());
			event.getNotifications().add(notification);
			petBusinessToBeUpdated.getEvents().add(event);
			return petBusinessToBeUpdated;
		}
		throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
				String.format(ErrorCode.NOT_FOUND.getMessage(), "PetBusinessId"));

	}
	

	private Event getEvent(PetBusiness petBusiness, String verifiedBy) {
		User user = userRepository.getUserByUsername(verifiedBy);
		Event event = new Event();
		event.setId(misUtil.generateId());
		event.setPetBusiness(petBusiness);
		event.setEventType(EventType.PETBUSINESS_VERIFICATION.name());
		event.setCreated(LocalDateTime.now());
		event.setTriggeredBy(user);
		return event;
	}

	private Notification getNotification(Event event, User receiver) {
		Notification notification = new Notification();
		notification.setCreated(LocalDateTime.now());
		notification.setId(misUtil.generateId());
		notification.setRead(false);
		notification.setMessage("MESSSAGE");
		notification.setEvent(event);
		notification.setReceiver(receiver);
		return notification;
	}

	@Override
	public boolean existById(String petBusinressId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	@Transactional
	public PetBusiness updatePetBusinessInfo(String petBusinessId, PetBusinessInfoEdit PetBusinessInfoEdit) {

		Optional<PetBusiness> petBusiness = petBusinessRepository.findById(petBusinessId);
		if (petBusiness.isPresent()) {
			petBusiness.get().setAddress(PetBusinessInfoEdit.getParsedAddress());
			petBusiness.get().setLatitude(PetBusinessInfoEdit.getLatitude());
			petBusiness.get().setLongitude(PetBusinessInfoEdit.getLongitude());
			petBusiness.get().setAbnNumber(Long.parseLong(PetBusinessInfoEdit.getAbnNumber()));
			petBusiness.get().setName(PetBusinessInfoEdit.getPetBusinessName());
			petBusiness.get().setPhoneNumber(PetBusinessInfoEdit.getPhoneNumber());
			petBusiness.get().setEmail(PetBusinessInfoEdit.getEmail());
			return petBusiness.get();
		} else {

			throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
					String.format(ErrorCode.NOT_FOUND.getMessage(), "petBusinessId"));
		}
	
	}

	@Override
	public Page<PetBusiness> getNearbyPetBusinessFromUser(int pageNumber, int perpage, String latiude, String longitude,
			String radius) {
		// TODO Auto-generated method stub
		return null;
	}

}
