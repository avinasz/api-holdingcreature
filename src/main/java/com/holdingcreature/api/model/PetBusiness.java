package com.holdingcreature.api.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "pet_business")
public class PetBusiness {




@Id
private String id;
@Column
private String name;
@Column(name = "phone_number")
private String phoneNumber;
@Column
private String email;
@JsonBackReference // Use @JsonBackReference on the side that should be ignored during serialization
@ManyToOne(cascade = CascadeType.PERSIST)
@JoinColumn(name = "user_id")
private User user;
@Column(name = "is_verified")
private boolean verified;
@Column(name = "is_bluetick")
private boolean blueTick;
@Column
private double longitude;
@Column
private double latitude;
@Column(name = "abn_no")
private Long abnNumber;


@Column(name = "location_address")
private String address;

 @Column(name="profile_pic_url", nullable=true)
 private String profilePicUrl;
 
 @Column(name="cover_photo_url", nullable=true)
 private String coverPicUrl;
 
	@OneToMany(mappedBy = "petBusiness", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	private List<Event> events = new ArrayList<>();
	
	@OneToMany(mappedBy = "petBusiness")
	private List<PetService> petServices = new ArrayList<>();
 



}