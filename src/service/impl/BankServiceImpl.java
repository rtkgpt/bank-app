package service.impl;

import domain.Account;
import repository.AccountRepository;
import service.BankService;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class BankServiceImpl implements BankService {
    AccountRepository accountRepository = new AccountRepository();
    int baseNumber = 0;

    @Override
    public String openAccount(String name, String email, String accountType) {
        String customerID = UUID.randomUUID().toString();



        String accountNumber = getAccountNumber();

        Account account = new Account(accountNumber, customerID, 0.0, accountType);
        accountRepository.save(account);
        return accountNumber;
    }

    public String getAccountNumber() {
        return String.format("AC%06d", ++baseNumber);
    }

    @Override
    public List<Account> listAccounts() {
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public Double deposit(String accountNumber, Double amount, String note) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found" + accountNumber));
        account.setBalance(account.getBalance() + amount);
        return account.getBalance();
    }
}
