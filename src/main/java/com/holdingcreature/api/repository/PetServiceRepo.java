package com.holdingcreature.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.holdingcreature.api.model.PetBusiness;
import com.holdingcreature.api.model.PetService;
@Repository
public interface PetServiceRepo extends JpaRepository<PetService, String>{

    public Optional<PetService> getPetServiceByName(String name);
    @Query(	"SELECT m FROM PetService m WHERE m.notes = 'isAdminCreated'")
    public List<PetService> findPetServicesListAddedbyAdmin();
   
    
    //this method is used to display petServices which are added by admin and admin created petservices have isAdminCreated in notes attribute in db
    
    @Query("SELECT i FROM PetService i where i.name LIKE %:searchText% AND i.notes = 'isAdminCreated'  ")
	List<PetService> searchPetServiceByText( @Param("searchText") String searchText);
	
    
    public List<PetService> findByNameOrderByPriceAsc(String serviceName);
	
	


}
