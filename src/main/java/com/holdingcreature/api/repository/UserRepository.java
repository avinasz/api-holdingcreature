package com.holdingcreature.api.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.holdingcreature.api.model.User;


@Repository
public interface UserRepository extends JpaRepository<User, String> {
	@EntityGraph(attributePaths = { "role","petBusiness" }, type = EntityGraph.EntityGraphType.LOAD)
	@Query("SELECT u FROM User u WHERE u.userName=:username")
	 public User getUserByUsername(String username);

//	@EntityGraph(attributePaths = { "role","restaurants" }, type = EntityGraph.EntityGraphType.LOAD)
//	@Query("SELECT u FROM User u WHERE u.username=:username")
//	public User getUserByUsername(@Param("username") String username);
//
//	@EntityGraph(attributePaths = { "role" }, type = EntityGraph.EntityGraphType.LOAD)
//	@Query("SELECT u FROM User u WHERE u.username=:username AND u.password=:password")
//	public User getUserByUsernameAndPassword(@Param("username") String username, @Param("password") String password);
//
//	@Query("SELECT u FROM User u WHERE u.phoneNumber=:phoneNumber")
//	public User getUserByPhoneNumber(@Param("phoneNumber") String phoneNumber);
//	
//	@Query(value="SELECT u FROM User u WHERE u.id = :userId ")
//	User findByUserId(@Param("userId")String userId);

}

