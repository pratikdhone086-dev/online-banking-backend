
package com.bank.admin;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bank.dto.AccountResponse;
import com.bank.entity.Account;
import com.bank.service.BankService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "https://online-banking-frontend-kappa.vercel.app"
})
public class AdminController {

    private final BankService bankService;

    public AdminController(BankService bankService) {
        this.bankService = bankService;
    }

    private AccountResponse convertToDTO(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccno(),
                account.getFullName(),
                account.getEmail(),
                account.getContact(),
                account.getAccountType(),
                account.getBalance(),
                account.getAccountStatus()
        );
    }

    // Get all customers
    @GetMapping("/dashboard")
    public ResponseEntity<List<AccountResponse>> getDashboard() {
        List<AccountResponse> customers = bankService.getAllAccounts()
                .stream()
                .map(this::convertToDTO)
                .toList();

        return ResponseEntity.ok(customers);
    }

    // Total customers
    @GetMapping("/customer-count")
    public ResponseEntity<Integer> getCustomerCount() {
        return ResponseEntity.ok(bankService.getAllAccounts().size());
    }

    // Active customers
    @GetMapping("/active-customers")
    public ResponseEntity<Integer> getActiveCustomers() {
        int count = (int) bankService.getAllAccounts().stream()
                .filter(a -> "ACTIVE".equalsIgnoreCase(a.getAccountStatus()))
                .count();

        return ResponseEntity.ok(count);
    }

    // Blocked customers
    @GetMapping("/blocked-customers")
    public ResponseEntity<Integer> getBlockedCustomers() {
        int count = (int) bankService.getAllAccounts().stream()
                .filter(a -> "BLOCKED".equalsIgnoreCase(a.getAccountStatus()))
                .count();

        return ResponseEntity.ok(count);
    }

    // Search customer by account number
    @GetMapping("/customer/{accno}")
    public ResponseEntity<AccountResponse> getCustomerByAccountNumber(
            @PathVariable Long accno) {

        Account account = bankService.getAllAccounts().stream()
                .filter(a -> a.getAccno().equals(accno))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Customer not found!"));

        return ResponseEntity.ok(convertToDTO(account));
    }

    // Search customer by email
    @GetMapping("/customer/email")
    public ResponseEntity<AccountResponse> getCustomerByEmail(
            @RequestParam String email) {

        Account account = bankService.getAccountByEmail(email);

        return ResponseEntity.ok(convertToDTO(account));
    }

    // Update customer account status
    @PutMapping("/customer/{id}/status")
    public ResponseEntity<AccountResponse> updateCustomerStatus(
            @PathVariable Integer id,
            @RequestParam String status) {

        Account account = bankService.updateAccountStatus(id, status);

        return ResponseEntity.ok(convertToDTO(account));
    }
}
