
package com.bank.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.entity.Account;
import com.bank.entity.TraHistory;
import com.bank.repository.BankRepository;
import com.bank.repository.TransactionRepository;

@Service
public class BankServiceImpl implements BankService {

    private final BankRepository bankRepository;
    private final TransactionRepository transactionRepository;
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public BankServiceImpl(
            BankRepository bankRepository,
            TransactionRepository transactionRepository) {

        this.bankRepository = bankRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Account createAccount(Account account) {

        if (account.getEmail() == null ||
                account.getEmail().isBlank()) {
            throw new RuntimeException("Email is required!");
        }

        if (account.getPasswordHash() == null ||
                account.getPasswordHash().length() < 8) {
            throw new RuntimeException(
                    "Password must contain at least 8 characters!");
        }

        if (bankRepository.findByEmail(account.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");
        }

        long accountNumber;

        do {
            accountNumber = 1000000000L +
                    new Random().nextInt(900000000);
        } while (bankRepository.findByAccno(accountNumber).isPresent());

        account.setAccno(accountNumber);
        account.setPasswordHash(
                passwordEncoder.encode(account.getPasswordHash()));
        account.setBalance(0.0);
        account.setAccountStatus("ACTIVE");

        return bankRepository.save(account);
    }

    @Override
    public Account getAccountById(Integer id) {
        return bankRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Account not found!"));
    }

    @Override
    public List<Account> getAllAccounts() {
        return bankRepository.findAll();
    }

    @Override
    public Account getAccountByEmail(String email) {
        return bankRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found!"));
    }

    @Override
    public Account updateAccount(Integer id, Account updatedAccount) {

        Account account = getAccountById(id);

        account.setFullName(updatedAccount.getFullName());
        account.setDob(updatedAccount.getDob());
        account.setContact(updatedAccount.getContact());
        account.setAge(updatedAccount.getAge());
        account.setGender(updatedAccount.getGender());
        account.setAccountType(updatedAccount.getAccountType());

        return bankRepository.save(account);
    }

    @Override
    @Transactional
    public Account depositMoney(Long accno, Double amount) {

        if (amount == null || amount <= 0) {
            throw new RuntimeException("Invalid deposit amount!");
        }

        Account account = bankRepository.findByAccno(accno)
                .orElseThrow(() ->
                        new RuntimeException("Account not found!"));

        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new RuntimeException("Account is not active!");
        }

        account.setBalance(account.getBalance() + amount);

        TraHistory transaction = new TraHistory();
        transaction.setTraType("DEPOSIT");
        transaction.setTraAmount(amount);
        transaction.setTraDate(LocalDateTime.now().toString());
        transaction.setAccount(account);

        transactionRepository.save(transaction);

        return bankRepository.save(account);
    }

    @Override
    @Transactional
    public Account withdrawMoney(Long accno, Double amount) {

        if (amount == null || amount <= 0) {
            throw new RuntimeException("Invalid withdrawal amount!");
        }

        Account account = bankRepository.findByAccno(accno)
                .orElseThrow(() ->
                        new RuntimeException("Account not found!"));

        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new RuntimeException("Account is not active!");
        }

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance!");
        }

        account.setBalance(account.getBalance() - amount);

        TraHistory transaction = new TraHistory();
        transaction.setTraType("WITHDRAW");
        transaction.setTraAmount(amount);
        transaction.setTraDate(LocalDateTime.now().toString());
        transaction.setAccount(account);

        transactionRepository.save(transaction);

        return bankRepository.save(account);
    }

    @Override
    public List<TraHistory> getTransactionHistory(Long accno) {

        bankRepository.findByAccno(accno)
                .orElseThrow(() ->
                        new RuntimeException("Account not found!"));

        return transactionRepository.findByAccount_Accno(accno);
    }

    @Override
    public Account login(String email, String password) {

        Account account = bankRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password!"));

        if (password == null ||
                !passwordEncoder.matches(
                        password, account.getPasswordHash())) {
            throw new RuntimeException("Invalid email or password!");
        }

        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new RuntimeException("Account is not active!");
        }

        return account;
    }

    @Override
    public Account updateAccountStatus(Integer id, String status) {

        Account account = getAccountById(id);

        if (!"ACTIVE".equalsIgnoreCase(status) &&
                !"BLOCKED".equalsIgnoreCase(status)) {
            throw new RuntimeException("Invalid account status!");
        }

        account.setAccountStatus(status.toUpperCase());

        return bankRepository.save(account);
    }
}
