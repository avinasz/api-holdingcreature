package com.holdingcreature.api.service;

import java.util.List;

import javax.transaction.Transactional;



import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;


//import org.apache.log4j.LogManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.AboutUsContentAddDto;
import com.holdingcreature.api.dto.AboutUsContentRequestDto;
import com.holdingcreature.api.exception.InvalidDataException;
import com.holdingcreature.api.exception.NotFoundException;
import com.holdingcreature.api.model.Content;
import com.holdingcreature.api.model.PetBusiness;
import com.holdingcreature.api.repository.ContentRepo;
import com.holdingcreature.api.repository.PetBusinessRepository;
import com.holdingcreature.api.util.MiscUtil;

@Service
public class ContentServiceImpl implements ContentService {

	private final Logger logger = LogManager.getLogger(ContentServiceImpl.class.getName());

	@Autowired
	private ContentRepo contentRepo;

	@Autowired
	private PetBusinessRepository petBusinessRepository;

	@Autowired
	private MiscUtil miscUtil;

	@Autowired
	private PetBusinessService petBusinessService;

	@Override
	@Transactional
	public Content getAboutDetailsByType(String petBusinessId, String type) {

		if (!petBusinessId.isEmpty() && petBusinessId != null) {
			Content contents = contentRepo.getAboutDetailsByType(petBusinessId, type.trim().toLowerCase());
			if (contents != null) {
				return contents;
			}
			logger.info("SEEMS LIKE WE DON'T HAVE ANY CONTENT FOR THE petBusinessId " + petBusinessId);
			throw new InvalidDataException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
					String.format(ErrorCode.NOT_FOUND.getMessage(), "PETBUSINESS Id and Content type"));
		}
		throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
				String.format(ErrorCode.NOT_FOUND.getMessage(), "PetBusiness Id And content type"));
	}

	@Override
	@Transactional
	public Content updateContent(String contentId, AboutUsContentRequestDto content) {
		Content existingContent = contentRepo.getContentById(contentId);
		if (existingContent != null) {
			if (content != null) {
				PetBusiness petBusiness = new PetBusiness();
				petBusiness.setId(existingContent.getPetBusiness().getId());
				existingContent.setTitle(content.getTitle().toLowerCase().trim());
				existingContent.setDescription(content.getDescription());
				return contentRepo.save(existingContent);
			}
		}
		logger.info("SEEMS LIKE WE DON'T HAVE ANY CONTENT FOR THE contentId " + contentId);
		throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
				String.format(ErrorCode.NOT_FOUND.getMessage(), "Content Id"));
	}

	@Override
	@Transactional
	public Content saveAboutUsContent(String petBusinessId, String type, AboutUsContentAddDto aboutUsContentAddDto) {
		Content content = new Content();
		PetBusiness petBusiness = petBusinessService.getPetBusinessById(petBusinessId);
		if (petBusiness != null) {
			if (!type.trim().isEmpty()) {
				Content contents = contentRepo.getAboutDetailsByType(petBusinessId, type);
				if (contents == null || contents.toString().isEmpty()) {
					if (aboutUsContentAddDto != null) {
						String id = miscUtil.generateId();
						content.setId(id);
						content.setTitle(aboutUsContentAddDto.getTitle().trim().toLowerCase());
						content.setDescription(aboutUsContentAddDto.getDescription());
						content.setType(type.toLowerCase().trim());
						content.setPetBusiness(petBusiness);
						contentRepo.save(content);
						return content;
					}
				} else {
					contents.setTitle(aboutUsContentAddDto.getTitle());
					contents.setDescription(aboutUsContentAddDto.getDescription());
					contentRepo.save(contents);
					return contents;
				}
			}
			throw new InvalidDataException(ErrorCode.INVALID_DATA.getCode(),ErrorCode.INVALID_DATA.name(),String.format(ErrorCode.INVALID_DATA.getMessage(), "Content Type"));
		}
		throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
				String.format(ErrorCode.NOT_FOUND.getMessage(), "petBusinessId"));
	}

	@Override
	@Transactional
	public List<Content> getAboutDetails(String petBusinessId) {
		if (petBusinessId != null && !"".equalsIgnoreCase(petBusinessId.trim())) {
			List<Content> contents = contentRepo.getAboutDetails(petBusinessId);
			if (contents == null) {
				throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
						String.format(ErrorCode.NOT_FOUND.getMessage(),
								"PetBusiness Id, Because it is not present In Content Table."));
			} else {
				return contents;
			}
		}
		throw new NotFoundException(ErrorCode.NOT_FOUND.getCode(), ErrorCode.NOT_FOUND.name(),
				String.format(ErrorCode.NOT_FOUND.getMessage(), "petBusdiness Id"));
	}
}