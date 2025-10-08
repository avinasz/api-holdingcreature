package com.holdingcreature.api.model;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="user")

public class User {
	@Id
	@Column
	private String id;
	
	@Column(name="name")
	private String name;
	
	@Column(name="user_name")
	private String userName;
	@Column
	private String password;
	@Column(name="phone_number")
	private String phoneNumber;
	
	private String salt;
	
	private String email;
	
	 @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	    @JoinColumn(name = "role_id")
	private Role role;
	 
	  @JsonManagedReference // Use @JsonManagedReference on the side that should be serialized
	    @OneToMany(mappedBy = "user")
	    private List<PetBusiness> petBusiness;

}
