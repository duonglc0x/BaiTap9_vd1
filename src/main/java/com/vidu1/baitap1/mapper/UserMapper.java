package com.vidu1.baitap1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.vidu1.baitap1.dto.UserDTO;
import com.vidu1.baitap1.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "roleName", source = "role.name")
    UserDTO toDTO(User user);
}
