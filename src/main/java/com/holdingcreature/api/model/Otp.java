package com.holdingcreature.api.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;

@Entity
@Table(name = "otp",indexes = {
        @Index(name = "idx_phone_number", columnList = "phone_number", unique = false),
        @Index(name = "idx_created", columnList = "created", unique = false),
        @Index(name = "idx_client_id", columnList = "client_id", unique = false)})
@Getter
@Setter
public class Otp {

    @Id
    private String id;

    @NotEmpty
    @Column(name = "client_id")
    private String clientId;

    @NotEmpty
    @Column(name = "phone_number")
    private String phoneNumber;

    @NotEmpty
    @Column(name = "code")
    private String code;

    @Column(name = "created")
    private LocalDateTime created;
}
