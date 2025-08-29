package com.holdingcreature.api.service;

import java.util.List;

import com.holdingcreature.api.dto.AboutUsContentAddDto;
import com.holdingcreature.api.dto.AboutUsContentRequestDto;
import com.holdingcreature.api.model.Content;



public interface ContentService {

	  public Content getAboutDetailsByType(String petBusinessId,String type);

	    Content updateContent(String contentId, AboutUsContentRequestDto content);
	    
	    Content saveAboutUsContent(String restaurantId, String type,AboutUsContentAddDto aboutUsContentDto);

		public List<Content> getAboutDetails(String petBusinessId);
}
