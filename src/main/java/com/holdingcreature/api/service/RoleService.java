package com.holdingcreature.api.service;

import com.holdingcreature.api.model.Role;

public interface RoleService {

    Role getRoleByName(String name);

    Role save(Role role);
}
