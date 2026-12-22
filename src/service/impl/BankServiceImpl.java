package service.impl;

import domain.Account;
import repository.AccountRepository;
import service.BankService;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class BankServiceImpl implements BankService {
    AccountRepository accountRepository = new AccountRepository();
    int baseNumber = 0;

    @Override
    public String openAccount(String name, String email, String accountType) {
        String customerID = UUID.randomUUID().toString();



        String accountNumber = String.format("AC%06d", ++baseNumber);

        Account account = new Account(accountNumber, customerID, 0.0, accountType);
        accountRepository.save(account);
        return accountNumber;
    }

    @Override
    public List<Account> listAccounts() {
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }
}
