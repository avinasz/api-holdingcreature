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
public interface PetBusinessMapper {
    PetBusinessResponseDto petBusinessToPetBusinessResponseDto(PetBusiness petBusiness);
    
    List<PetBusiness> petBusinessessToListOfPetBusinessResponseDto(List<PetBusiness> restaurants);

    @Mapping(source = "notifications", target = "notificationIds", qualifiedByName = "notificationToNotificationId")
    @Mapping(source="petBusiness.id", target="id")
    PetBusinessVerificationResponseDto getPetBusinessVerificationResponse(PetBusiness petBusiness, List<Notification> notifications);

    @Named("notificationToNotificationId")
   public static String notificationToNotificationId(Notification notification) {
       return notification.getId();
    }

}
