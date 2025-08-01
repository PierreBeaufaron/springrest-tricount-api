package com.humanbooster.cda.springrestexam.controller.dto;

import com.humanbooster.cda.springrestexam.controller.dto.user.UserShortDTO;
import com.humanbooster.cda.springrestexam.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserShortDTO converToUserShortDTO(User user);
}
