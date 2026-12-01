
package com.bank.controller;
import jakarta.validation.Valid;
import java.util.List;
import com.bank.entity.TraHistory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bank.entity.Account;
import com.bank.service.BankService;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "https://online-banking-frontend-kappa.vercel.app"
})
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @PostMapping("/register")
    public ResponseEntity<Account> createAccount(@Valid @RequestBody Account account) {
        Account savedAccount = bankService.createAccount(account);
        return new ResponseEntity<>(savedAccount, HttpStatus.CREATED);
    }

    @PostMapping("/deposit")
    public ResponseEntity<Account> depositMoney(
            @RequestParam("accno") Long accno,
            @RequestParam("amount") Double amount) {

        Account account = bankService.depositMoney(accno, amount);

        return ResponseEntity.ok(account);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccount(
            @PathVariable Integer id) {

        return ResponseEntity.ok(bankService.getAccountById(id));
    }

    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(bankService.getAllAccounts());
    }

    @GetMapping("/search")
    public ResponseEntity<Account> getAccountByEmail(
            @RequestParam("email") String email) {

        return ResponseEntity.ok(bankService.getAccountByEmail(email));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(
            @PathVariable Integer id,
            @RequestBody Account account) {

        return ResponseEntity.ok(
                bankService.updateAccount(id, account));
    }

@PostMapping("/withdraw")
public ResponseEntity<Account> withdrawMoney(
        @RequestParam("accno") Long accno,
        @RequestParam("amount") Double amount) {

    Account account = bankService.withdrawMoney(accno, amount);

    return ResponseEntity.ok(account);
}

@GetMapping("/transactions/{accno}")
public ResponseEntity<List<TraHistory>> getTransactionHistory(
        @PathVariable Long accno) {

    List<TraHistory> transactions =
            bankService.getTransactionHistory(accno);

    return ResponseEntity.ok(transactions);
}

@PostMapping("/login")
public ResponseEntity<Account> login(@RequestBody Account account) {

    Account loggedInAccount = bankService.login(
            account.getEmail(),
            account.getPasswordHash()
    );

    return ResponseEntity.ok(loggedInAccount);
}


@PutMapping("/{id}/status")
public ResponseEntity<Account> updateAccountStatus(
        @PathVariable Integer id,
        @RequestParam String status) {

    Account account = bankService.updateAccountStatus(id, status);

    return ResponseEntity.ok(account);
}


}
