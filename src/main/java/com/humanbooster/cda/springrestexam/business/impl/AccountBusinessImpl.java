package com.humanbooster.cda.springrestexam.business.impl;

import com.humanbooster.cda.springrestexam.business.AccountBusiness;
import com.humanbooster.cda.springrestexam.controller.dto.account.AccountBalanceDTO;
import com.humanbooster.cda.springrestexam.entity.Account;
import com.humanbooster.cda.springrestexam.entity.Spent;
import com.humanbooster.cda.springrestexam.entity.User;
import com.humanbooster.cda.springrestexam.repository.AccountRepository;
import com.humanbooster.cda.springrestexam.repository.SpentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AccountBusinessImpl implements AccountBusiness {
    private final AccountRepository accountRepository;
    private final SpentRepository spentRepository;

    public AccountBusinessImpl(AccountRepository accountRepository,
                               SpentRepository spentRepository) {
        this.accountRepository = accountRepository;
        this.spentRepository = spentRepository;
    }

    @Override
    public List<Account> getAccountsForUser(User user) {
        return accountRepository.findByUsers_Id(user.getId());
    }

    @Override
    public List<Spent> getSpents(String accountId) {
        Account account = findAccountOrThrow(accountId);
        return account.getSpents();
    }

    @Override
    public AccountBalanceDTO getBalance(String accountId) {
        Account account = findAccountOrThrow(accountId);

        // Calculer la somme des dépenses d'un compte
        double total = account.getSpents().stream()
                .mapToDouble(Spent::getAmount)
                .sum();

        // Création du map User / équilibre
        Map<String, Double> balance = new HashMap<>();

        // Calcul des parts
        double part = total / account.getUsers().size();

        for (User user : account.getUsers()) {
            // récupération du total des dépenses de chaque user
            double userSpent = account.getSpents().stream()
                    .filter(s -> s.getUser().equals(user))
                    .mapToDouble(Spent::getAmount)
                    .sum();

            // On put dans le map
            balance.put(user.getUsername(), round(userSpent - part));
        }

        // Appel de la méthode de calcul / écriture des dettes
        List<String> debts = calculateDebts(balance);

        // Renvoie sous forme DTO
        return new AccountBalanceDTO(account.getId(), round(total), balance, debts);
    }

    @Override
    public Spent addSpent(String accountId, User user, Spent spent) {
        Account account = findAccountOrThrow(accountId);

        // Vérifier que le User participe à ce compte
        if (!account.getUsers().contains(user)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Vous n'êtes pas membre de ce compte");
        }

        spent.setUser(user);
        spent.setAccount(account);

        return spentRepository.save(spent);
    }

    @Override
    public void deleteSpent(String accountId, String spentId, User user) {
        Account account = findAccountOrThrow(accountId);
        Spent spent = spentRepository.findById(spentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (!spent.getUser().equals(user)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Vous n'avez pas entré cette dépense");
        }
        spentRepository.delete(spent);
    }

    // Throw erreur si compte n'existe pas
    private Account findAccountOrThrow(String accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
    }

    // Arrondir les somme en centimes
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    // Calcule des dettes
    private List<String> calculateDebts(Map<String, Double> balance) {
        List<String> debts = new ArrayList<>();

        // Séparer créditeurs et débiteurs
        Map<String, Double> creditors = new HashMap<>();
        Map<String, Double> debtors = new HashMap<>();

        for (var b : balance.entrySet()) {
            if (b.getValue() > 0) {
                creditors.put(b.getKey(), b.getValue());
            } else if (b.getValue() < 0) {
                debtors.put(b.getKey(), -b.getValue());
            }
        }

        // Boucle dans une boucle, on parcourt débiteurs → créditeurs
        for (var debtor : new ArrayList<>(debtors.keySet())) {
            // On récupère la dette par débiteur
            double amountToPay = debtors.get(debtor);

            for (var creditor : new ArrayList<>(creditors.keySet())) {
                // On récupère la créance par créancier
                double amountToReceive = creditors.get(creditor);

                if (amountToPay == 0) break;

                // On soustrait au calcul le remboursement au premier créancier
                double amount = Math.min(amountToPay, amountToReceive);
                if (amount > 0) {
                    debts.add(debtor + " doit " + round(amount) + " à " + creditor);

                    // On met à jour les dettes / créances
                    amountToPay = round(amountToPay - amount);
                    amountToReceive = round(amountToReceive - amount);

                    // On réassigne le créancier
                    creditors.put(creditor, amountToReceive);
                }
            }
        }

        return debts;
    }
}
