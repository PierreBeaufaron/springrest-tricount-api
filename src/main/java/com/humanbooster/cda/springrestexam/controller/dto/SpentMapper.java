package com.humanbooster.cda.springrestexam.controller.dto;

import com.humanbooster.cda.springrestexam.controller.dto.account.AccountShortDTO;
import com.humanbooster.cda.springrestexam.controller.dto.spent.PostSpentDTO;
import com.humanbooster.cda.springrestexam.controller.dto.spent.SpentByAccountDTO;
import com.humanbooster.cda.springrestexam.controller.dto.spent.SpentByUserDTO;
import com.humanbooster.cda.springrestexam.entity.Account;
import com.humanbooster.cda.springrestexam.entity.Spent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SpentMapper {

    @Mapping(target = "user", source = "user")
    SpentByAccountDTO toByAccountDto(Spent spent);

    @Mapping(target = "account", source = "account")
    SpentByUserDTO toByUserDto(Spent spent);

    Spent toSpent(PostSpentDTO dto);

}
