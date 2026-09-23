package com.makhlouk.bankaccountservice.web;

import com.makhlouk.bankaccountservice.dto.BankAccountRequestDTO;
import com.makhlouk.bankaccountservice.dto.BankAccountResponseDTO;
import com.makhlouk.bankaccountservice.entities.BankAccount;
import com.makhlouk.bankaccountservice.mappers.AccountMapper;
import com.makhlouk.bankaccountservice.repositories.BankAccountRepository;
import com.makhlouk.bankaccountservice.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AccountRestController {
    private final BankAccountRepository bankAccountRepository;
    private final AccountService accountService;
    private final AccountMapper accountMapper;

    public AccountRestController(
            BankAccountRepository bankAccountRepository,
            AccountService accountService,
            AccountMapper accountMapper) {
        this.bankAccountRepository = bankAccountRepository;
        this.accountService = accountService;
        this.accountMapper = accountMapper;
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
    public BankAccountResponseDTO save(@RequestBody BankAccountRequestDTO requestDTO) {
        return accountService.addAccount(requestDTO);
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
