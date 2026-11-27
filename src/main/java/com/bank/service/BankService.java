
package com.bank.service;
import com.bank.entity.TraHistory;
import java.util.List;

import com.bank.entity.Account;

public interface BankService {

    Account createAccount(Account account);

    Account getAccountById(Integer id);
    List<TraHistory> getTransactionHistory(Long accno);
    List<Account> getAllAccounts();
    Account login(String email, String password);
    Account getAccountByEmail(String email);
    Account updateAccountStatus(Integer id, String status);
    Account updateAccount(Integer id, Account account);

    Account depositMoney(Long accno, Double amount);

    Account withdrawMoney(Long accno, Double amount);
}
