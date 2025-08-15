package com.holdingcreature.api.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "event", indexes = {
        @Index(name = "idx_event_type", columnList = "event_type", unique = false),
        @Index(name = "idx_created", columnList = "created", unique = false)})
public class Event {

    @Id
    @Column(name = "id")
    private String id;

    @NotEmpty
    @Column(name = "event_type")
    private String eventType;

    @Column(name = "created")
    private LocalDateTime created;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "triggered_by")
    private User triggeredBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id")
    private PetBusiness petBusiness;

    @OneToMany(mappedBy = "event",cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    private List<Notification> notifications = new ArrayList<>();

}
