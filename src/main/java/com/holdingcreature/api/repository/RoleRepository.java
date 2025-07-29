package com.holdingcreature.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.holdingcreature.api.model.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
	@Query("SELECT u FROM Role u WHERE u.name=:name")
	public Role getRoleByName(@Param("name") String name);


}
