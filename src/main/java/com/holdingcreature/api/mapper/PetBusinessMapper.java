package com.holdingcreature.api.mapper;



import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.holdingcreature.api.dto.PetBusinessResponseDto;
import com.holdingcreature.api.dto.PetBusinessVerificationResponseDto;
import com.holdingcreature.api.model.Notification;
import com.holdingcreature.api.model.PetBusiness;

@Mapper(componentModel = "spring")
public abstract class PetBusinessMapper {
   public abstract PetBusinessResponseDto petBusinessToPetBusinessResponseDto(PetBusiness petBusiness);
    
    public abstract List<PetBusiness> petBusinessessToListOfPetBusinessResponseDto(List<PetBusiness> petBusinesses);

    @Mapping(source = "notifications", target = "notificationIds", qualifiedByName = "notificationToNotificationId")
    @Mapping(source="petBusiness.id", target="id")
	public
	
	abstract
    PetBusinessVerificationResponseDto getPetBusinessVerificationResponse(PetBusiness petBusiness, List<Notification> notifications);

    @Named("notificationToNotificationId")
   public static String notificationToNotificationId(Notification notification) {
       return notification.getId();
    }

}
