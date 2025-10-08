package com.holdingcreature.api.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.holdingcreature.api.dto.AboutUsContentUpdateDto;
import com.holdingcreature.api.dto.ContentDto;
import com.holdingcreature.api.model.Content;




@Mapper
public interface ContentMapper {

    ContentMapper INSTANCE = Mappers.getMapper(ContentMapper.class);

    ContentDto contentToContentDto(Content content);
    
    @Mapping(source = "petBusiness", target = "petBusiness")
    AboutUsContentUpdateDto contentToAboutUsContentUpdateDto(Content content);


    
    List<ContentDto> contentListToContentDtoList(List<Content> contentList);

}
