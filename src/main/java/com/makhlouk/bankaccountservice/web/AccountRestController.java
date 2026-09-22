package com.makhlouk.bankaccountservice.web;

import com.makhlouk.bankaccountservice.entities.BankAccount;
import com.makhlouk.bankaccountservice.repositories.BankAccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class AccountRestController {
    private final BankAccountRepository bankAccountRepository;

    public AccountRestController(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    @GetMapping("/bankAccounts")
    public List<BankAccount> bankAccounts() {
        return bankAccountRepository.findAll();
    }

    @GetMapping("/bankAccounts/{id}")
    public BankAccount bankAccount(@PathVariable String id) {
        return bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Bank account with id '%s' was not found", id)));
    }

    @PostMapping("/bankAccounts")
    public BankAccount save(@RequestBody BankAccount bankAccount) {
        if (bankAccount.getId() == null) {
            bankAccount.setId(UUID.randomUUID().toString());
        }
        if (bankAccount.getCreateAt() == null) {
            bankAccount.setCreateAt(new Date());
        }
        return bankAccountRepository.save(bankAccount);
    }

    @PutMapping("/bankAccounts/{id}")
    public BankAccount update(@PathVariable String id, @RequestBody BankAccount bankAccount) {
        BankAccount existingAccount = bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        String.format("Bank account with id '%s' was not found", id)));
        if (bankAccount.getBalance() != null) {
            existingAccount.setBalance(bankAccount.getBalance());
        }
        if (bankAccount.getCreateAt() != null) {
            existingAccount.setCreateAt(bankAccount.getCreateAt());
        }
        if (bankAccount.getType() != null) {
            existingAccount.setType(bankAccount.getType());
        }
        if (bankAccount.getCurrency() != null) {
            existingAccount.setCurrency(bankAccount.getCurrency());
        }
        return bankAccountRepository.save(existingAccount);
    }

    @DeleteMapping("/bankAccounts/{id}")
    public void deleteAccount(@PathVariable String id) {
        bankAccountRepository.deleteById(id);
    }
}
