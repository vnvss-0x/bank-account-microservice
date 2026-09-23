package com.makhlouk.bankaccountservice.service;

import com.makhlouk.bankaccountservice.dto.BankAccountRequestDTO;
import com.makhlouk.bankaccountservice.dto.BankAccountResponseDTO;
import com.makhlouk.bankaccountservice.entities.BankAccount;
import com.makhlouk.bankaccountservice.mappers.AccountMapper;
import com.makhlouk.bankaccountservice.repositories.BankAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.UUID;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {
    private final BankAccountRepository bankAccountRepository;
    private final AccountMapper accountMapper;

    public AccountServiceImpl(BankAccountRepository bankAccountRepository, AccountMapper accountMapper) {
        this.bankAccountRepository = bankAccountRepository;
        this.accountMapper = accountMapper;
    }

    @Override
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO) {
        BankAccount newAccount = BankAccount.builder()
                .id(UUID.randomUUID().toString())
                .createAt(new Date())
                .balance(bankAccountDTO.getBalance())
                .type(bankAccountDTO.getType())
                .currency(bankAccountDTO.getCurrency())
                .build();
        BankAccount savedAccount = bankAccountRepository.save(newAccount);
        return accountMapper.fromBankAccount(savedAccount);
    }
}
