package com.holdingcreature.api.constant;

import lombok.Getter;

@Getter
public enum UserRole {
    SUPER_ADMIN("Super Admin"),
    RESTAURANT_OWNER("Restaurant Owner");

    private final String name;

    UserRole(String name) {
        this.name = name;
    }

}
