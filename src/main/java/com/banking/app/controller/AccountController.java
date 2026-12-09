
package com.banking.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Iterator;

// Banking Microservice - Developer 1 changes
@RestController
public class AccountController {

    // Shared storage for bank accounts
    private static final List<Map<String, Object>> accounts =
        new ArrayList<>(List.of(
            Map.of(
                "accountNumber", 1001,
                "accountHolder", "Rahul",
                "balance", 25000
            ),
            Map.of(
                "accountNumber", 1002,
                "accountHolder", "John",
                "balance", 40000
            )
        ));

    // API 1: Get all accounts
    @GetMapping("/api/accounts")
    public List<Map<String, Object>> getAccounts() {

        return accounts;
    }

    // API 2: Get account by account number
    @GetMapping("/api/accounts/{accountNumber}")
    public Map<String, Object> getAccount(
            @PathVariable int accountNumber) {

        for (Map<String, Object> account : accounts) {

            int number = ((Number) account.get("accountNumber")).intValue();

            if (number == accountNumber) {
                return account;
            }
        }

        return Map.of("message", "Account not found");
    }

    // API 3: Create a new account
    @PostMapping("/api/accounts")
    public Map<String, Object> createAccount(
            @RequestBody Map<String, Object> account) {

        accounts.add(account);

        return Map.of(
            "message", "Account created successfully",
            "accountDetails", account
        );
    }
    // API 4: Update an existing account
@PutMapping("/api/accounts/{accountNumber}")
public Map<String, Object> updateAccount(
        @PathVariable int accountNumber,
        @RequestBody Map<String, Object> updatedAccount) {

    for (Map<String, Object> account : accounts) {

        int number = ((Number) account.get("accountNumber")).intValue();

        if (number == accountNumber) {

            account.put("accountHolder", updatedAccount.get("accountHolder"));
            account.put("balance", updatedAccount.get("balance"));

            return Map.of(
                "message", "Account updated successfully",
                "accountDetails", account
            );
        }
    }

    return Map.of("message", "Account not found");
}
// API 5: Delete an account
@DeleteMapping("/api/accounts/{accountNumber}")
public Map<String, Object> deleteAccount(
        @PathVariable int accountNumber) {

    Iterator<Map<String, Object>> iterator = accounts.iterator();

    while (iterator.hasNext()) {

        Map<String, Object> account = iterator.next();

        int number = ((Number) account.get("accountNumber")).intValue();

        if (number == accountNumber) {

            iterator.remove();

            return Map.of(
                "message", "Account deleted successfully",
                "accountNumber", accountNumber
            );
        }
    }

    return Map.of("message", "Account not found");
}
}
