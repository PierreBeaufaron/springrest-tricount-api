package com.humanbooster.cda.springrestexam.business;

import com.humanbooster.cda.springrestexam.controller.dto.account.AccountBalanceDTO;
import com.humanbooster.cda.springrestexam.controller.dto.spent.PostSpentDTO;
import com.humanbooster.cda.springrestexam.controller.dto.spent.SpentByAccountDTO;
import com.humanbooster.cda.springrestexam.entity.Account;
import com.humanbooster.cda.springrestexam.entity.Spent;
import com.humanbooster.cda.springrestexam.entity.User;

import java.util.List;

public interface AccountBusiness {
    List<Account> getAccountsForUser(User user);
    List<Spent> getSpents(String accountId);
    AccountBalanceDTO getBalance(String accountId);
    Spent addSpent(String accountId, User user, Spent spent);
    void deleteSpent(String accountId, String spentId, User user);

}
