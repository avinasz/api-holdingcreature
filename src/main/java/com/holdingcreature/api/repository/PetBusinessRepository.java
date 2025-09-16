package com.holdingcreature.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.holdingcreature.api.model.PetBusiness;
@Repository
public interface PetBusinessRepository  extends JpaRepository<PetBusiness, String>{

//    @Query("SELECT pb FROM PetBusiness pb JOIN pb.petService ps WHERE ps.name = :serviceName ORDER BY ps.price ASC")
//
//    public List<PetBusiness> findBusinessesByServiceNameOrderByPriceAsc(@Param(value = "serviceName") String serviceName);
}
