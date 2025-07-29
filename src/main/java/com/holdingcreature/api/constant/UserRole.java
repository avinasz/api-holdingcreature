package com.holdingcreature.api.constant;

import lombok.Getter;

@Getter
public enum UserRole {
    SUPER_ADMIN("Super Admin"),
    PET_BUSINESS_OWNER("PetBusiness Owner");

    private final String name;

    UserRole(String name) {
        this.name = name;
    }

}
