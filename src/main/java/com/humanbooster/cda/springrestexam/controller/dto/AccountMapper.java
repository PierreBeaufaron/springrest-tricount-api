package com.humanbooster.cda.springrestexam.controller.dto;

import com.humanbooster.cda.springrestexam.controller.dto.account.AccountShortDTO;
import com.humanbooster.cda.springrestexam.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AccountMapper {
    AccountShortDTO converToAccountShortDTO(Account account);
}
