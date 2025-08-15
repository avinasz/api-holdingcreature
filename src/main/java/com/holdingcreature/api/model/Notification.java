package com.holdingcreature.api.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "notification", indexes = {
        @Index(name = "idx_read", columnList = "read", unique = false),
        @Index(name = "idx_created", columnList = "created", unique = false),})
public class Notification {

    @Id
    @Column(name = "id")
    private String id;

    @NotEmpty
    @Column(name = "message")
    private String message;

    @Column(name = "link")
    private String link;

    @Column(name = "`read`")
    private boolean read;

    @Column(name = "created")
    private LocalDateTime created;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_user_id")
    private User receiver;

}
