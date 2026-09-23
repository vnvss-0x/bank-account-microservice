package com.makhlouk.bankaccountservice.service;

import com.makhlouk.bankaccountservice.dto.BankAccountRequestDTO;
import com.makhlouk.bankaccountservice.dto.BankAccountResponseDTO;

public interface AccountService {
    BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO);
}
