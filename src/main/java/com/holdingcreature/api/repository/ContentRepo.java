package com.holdingcreature.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.holdingcreature.api.model.Content;


@Repository
public interface ContentRepo extends JpaRepository<Content,String> {

	 @Query("SELECT c FROM Content c WHERE c.petBusiness.id = :petBusinessId")
	 List<Content> getAboutDetails(@Param("petBusinessId") String petBusinessId);
	 
	 @Query("SELECT c FROM Content c WHERE c.petBusiness.id = :petBusinessId AND c.type = :type")
	 Content getAboutDetailsByType(@Param("petBusinessId") String petBusinessId, @Param("type") String type);


	 @Query("SELECT c FROM Content c WHERE c.id = :contentId")
	 Content getContentById(@Param("contentId") String contentId);
}
