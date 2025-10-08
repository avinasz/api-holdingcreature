package com.holdingcreature.api.model;

import javax.persistence.*;
import java.math.BigDecimal;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pet_service_detail")
@Getter
@Setter
@NoArgsConstructor
public class PetServiceDetail {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "business_id", nullable = false)
    private PetBusiness petBusiness;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_service_id", nullable = false)
    private PetService petService;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "duration_minutes")
    private int durationMinutes;

    @Column(length = 500)
    private String notes; // e.g., "Includes nail trimming", "Weekend surcharge applies"
}
