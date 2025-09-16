package com.holdingcreature.api.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import org.springframework.beans.factory.annotation.Autowired;

import com.holdingcreature.api.dto.PetServiceResponseDto;
import com.holdingcreature.api.model.PetService;
import com.holdingcreature.api.util.MiscUtil;



@Mapper(componentModel = "spring", uses = PetBusinessMapper.class)

public abstract class PetServiceMapper {

	@Autowired
	protected MiscUtil miscUtil;

//	@Mapping(source = "menuCategory.parentMenuCategory.id", target = "parentMenuCategory.id")
//	@Mapping(source = "menuCategory.parentMenuCategory.name", target = "parentMenuCategory.name")
	public abstract PetServiceResponseDto petServiceToPetServiceResponseDto(PetService petService);
	
	public abstract List<PetServiceResponseDto> petServiceListToPetServiceListResponseDto(List<PetService> petServiceList);


//	@Mapping(target = "id", expression = "java(menuCategoryId==null?miscUtil.generateId():menuCategoryId)")
//	@Mapping(source = "menuCategoryRequestDto.restaurantId", target = "restaurant.id")
//	@Mapping(source = "menuCategoryRequestDto.parentId", target = "parentMenuCategory.id")

//	public abstract PetService petServiceRequestDtoToPetService(String menuCategoryId,
//			MenuCategoryRequestDto menuCategoryRequestDto);
//
//	public MenuCategory menuCategoryRequestDtoToMenuCategory(MenuCategoryRequestDto menuCategoryRequestDto) {
//		return menuCategoryRequestDtoToMenuCategory(null, menuCategoryRequestDto);
//
//	}
//
//	public abstract List<MenuCategoryResponseDto> menuCategoriestoMenuCategoryResponseList(
//			List<MenuCategory> menuCategories);
//
//	public abstract List<SubMenuCategoryResponseDto> menuCategoryListToSubMenuCategoryResponseList(
//			List<MenuCategory> menuCategory);
//
//	@Mapping(target = "id", source = "id")
//	@Mapping(source = "name", target = "name")
//	@Mapping(source = "restaurant.id", target = "restaurantId")
//	@Mapping(source = "parentMenuCategory.id", target = "parentMenuCategoryId")
//	public abstract SubMenuCategoryResponseDto menuCategoryToSubMenuCategoryResponse(MenuCategory menuCategory);

}
