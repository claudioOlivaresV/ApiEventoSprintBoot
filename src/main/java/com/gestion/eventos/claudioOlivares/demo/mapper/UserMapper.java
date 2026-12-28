package com.gestion.eventos.claudioOlivares.demo.mapper;

import com.gestion.eventos.claudioOlivares.demo.api.domain.Role;
import com.gestion.eventos.claudioOlivares.demo.api.domain.User;
import com.gestion.eventos.claudioOlivares.demo.dto.RegisterDto;
import com.gestion.eventos.claudioOlivares.demo.repository.RoleRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collections;
import java.util.Set;


@Mapper(componentModel = "spring")
public abstract class UserMapper {
    @Autowired
    protected RoleRepository roleRepository;

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "id", ignore = true)
    // registedto que tome el metodo mapRoleStringsToRoles para mapear los roles de tipo String a Role
    @Mapping(target = "roles", source = "roles", qualifiedByName = "mapRoleStringsToRoles")
    public abstract User registerDtoToUser(RegisterDto registerDto);

    @Named("mapRoleStringsToRoles")
    public Set<Role> mapRoleStringsToRoles(Set<String> roleNames) {

        if(roleNames== null || roleNames.isEmpty()) {
            return roleRepository.findByName("ROLE_USER")
                    .map(Collections::singleton)
                    .orElseThrow(() -> new IllegalArgumentException("Default role not found"));
        }
        return roleNames.stream()
                .map(roleString -> roleRepository.findByName(roleString)
                        .orElseThrow(() -> new IllegalArgumentException("Role not found: " + roleString)))
                .collect(java.util.stream.Collectors.toSet());
    }
}
