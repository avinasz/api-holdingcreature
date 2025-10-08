package com.holdingcreature.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.holdingcreature.api.model.Role;
import com.holdingcreature.api.repository.RoleRepository;



@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public Role getRoleByName(String name) {
        return roleRepository.getRoleByName(name);
    }

    @Override
    public Role save(Role role) {
        return roleRepository.save(role);
    }


}
