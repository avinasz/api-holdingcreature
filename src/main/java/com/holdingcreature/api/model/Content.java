package com.holdingcreature.api.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

import lombok.Data;

@Entity
@Data
@Table(name = "content")
public class Content {

    @Id
    @Column(name="id")
    private String id;

    @Column(name = "title")
    private String title;

    @Column(name = "description", columnDefinition = "TEXT") 
    private String description;
    
    @Column(name="type")
    private String type;

    @ManyToOne
    @JoinColumn(name = "petBusiness_id")
    @JsonBackReference 
    private PetBusiness petBusiness;

}
