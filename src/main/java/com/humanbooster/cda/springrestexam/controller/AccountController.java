package com.humanbooster.cda.springrestexam.controller;

import com.humanbooster.cda.springrestexam.business.AccountBusiness;
import com.humanbooster.cda.springrestexam.controller.dto.AccountMapper;
import com.humanbooster.cda.springrestexam.controller.dto.SpentMapper;
import com.humanbooster.cda.springrestexam.controller.dto.account.AccountBalanceDTO;
import com.humanbooster.cda.springrestexam.controller.dto.account.AccountShortDTO;
import com.humanbooster.cda.springrestexam.controller.dto.spent.PostSpentDTO;
import com.humanbooster.cda.springrestexam.controller.dto.spent.SpentByAccountDTO;
import com.humanbooster.cda.springrestexam.entity.Spent;
import com.humanbooster.cda.springrestexam.entity.User;
import com.humanbooster.cda.springrestexam.repository.AccountRepository;
import com.humanbooster.cda.springrestexam.repository.SpentRepository;
import com.humanbooster.cda.springrestexam.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountBusiness accountBusiness;
    private final AccountMapper accountMapper;
    private final SpentMapper spentMapper;

    public AccountController(AccountBusiness accountBusiness,
                             AccountMapper accountMapper,
                             SpentMapper spentMapper) {
        this.accountBusiness = accountBusiness;
        this.accountMapper = accountMapper;
        this.spentMapper = spentMapper;
    }

    @GetMapping
    public List<AccountShortDTO> getAccounts(@AuthenticationPrincipal User user) {
        return accountBusiness.getAccountsForUser(user)
                .stream()
                .map(accountMapper::converToAccountShortDTO)
                .toList();
    }

    @GetMapping("/{id}/spents")
    public List<SpentByAccountDTO> getAccountSpents(@PathVariable String id) {
        return accountBusiness.getSpents(id)
                .stream()
                .map(spentMapper::toByAccountDto)
                .toList();
    }

    @GetMapping("/{id}/balance")
    public AccountBalanceDTO getAccountBalance(@PathVariable String id) {
        return accountBusiness.getBalance(id);
    }

    @PostMapping("/{id}/spents")
    @ResponseStatus(HttpStatus.CREATED)
    public SpentByAccountDTO addSpentInAccount(
            @PathVariable String id,
            @AuthenticationPrincipal User user,
            @RequestBody @Valid PostSpentDTO dto) {
        return spentMapper.toByAccountDto(accountBusiness.addSpent(id, user, spentMapper.toSpent(dto)));
    }

    @DeleteMapping("/{id}/spents/{spentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSpent(
            @PathVariable String id,
            @PathVariable String spentId,
            @AuthenticationPrincipal User user) {
        accountBusiness.deleteSpent(id, spentId, user);
    }

}
