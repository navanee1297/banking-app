
package com.banking.app.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Iterator;

@Service
public class AccountService {

    // Store bank accounts in memory
    private final List<Map<String, Object>> accounts =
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

    // API logic 1: Get all accounts
    public List<Map<String, Object>> getAllAccounts() {
        return accounts;
    }

    // API logic 2: Get account by number
    public Map<String, Object> getAccountByNumber(int accountNumber) {

        for (Map<String, Object> account : accounts) {

            int number = ((Number) account.get("accountNumber")).intValue();

            if (number == accountNumber) {
                return account;
            }
        }

        return null;
    }

    // API logic 3: Create account
    public Map<String, Object> createAccount(Map<String, Object> account) {

        accounts.add(account);

        return account;
    }

    // API logic 4: Update account
    public Map<String, Object> updateAccount(
            int accountNumber,
            Map<String, Object> updatedAccount) {

        Map<String, Object> account = getAccountByNumber(accountNumber);

        if (account == null) {
            return null;
        }

        account.put("accountHolder", updatedAccount.get("accountHolder"));
        account.put("balance", updatedAccount.get("balance"));

        return account;
    }

    // API logic 5: Delete account
    public boolean deleteAccount(int accountNumber) {

        Iterator<Map<String, Object>> iterator = accounts.iterator();

        while (iterator.hasNext()) {

            Map<String, Object> account = iterator.next();

            int number = ((Number) account.get("accountNumber")).intValue();

            if (number == accountNumber) {

                iterator.remove();

                return true;
            }
        }

        return false;
    }
}
