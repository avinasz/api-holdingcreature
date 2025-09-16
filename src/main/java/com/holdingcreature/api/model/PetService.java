package com.holdingcreature.api.model;

import javax.persistence.*;



import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pet_service")
@Getter
@Setter
@NoArgsConstructor
public class PetService {

    @Id
    private String id;

    @Column(nullable = false)
    private String name; // e.g., Grooming, Vet Consultation

    @Column(length = 500)
    private String description;

    @OneToMany(mappedBy = "petService", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PetServiceDetail> petServiceDetail = new ArrayList<>();
    

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "pet_business_id")
	private PetBusiness petBusiness;
	
	@Column
	private Double price;
	@Column
	private String duration;
	@Column
	private String notes;


}
