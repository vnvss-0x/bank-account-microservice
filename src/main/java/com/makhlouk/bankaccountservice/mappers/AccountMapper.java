package com.makhlouk.bankaccountservice.mappers;

import com.makhlouk.bankaccountservice.dto.BankAccountResponseDTO;
import com.makhlouk.bankaccountservice.entities.BankAccount;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {
    public BankAccountResponseDTO fromBankAccount(BankAccount bankAccount) {
        if (bankAccount == null) {
            return null;
        }
        return BankAccountResponseDTO.builder()
                .id(bankAccount.getId())
                .createAt(bankAccount.getCreateAt())
                .balance(bankAccount.getBalance())
                .currency(bankAccount.getCurrency())
                .type(bankAccount.getType())
                .build();
    }
}
