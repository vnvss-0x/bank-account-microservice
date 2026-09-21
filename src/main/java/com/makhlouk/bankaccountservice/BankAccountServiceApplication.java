package com.makhlouk.bankaccountservice;

import com.makhlouk.bankaccountservice.entities.BankAccount;
import com.makhlouk.bankaccountservice.enums.AccountType;
import com.makhlouk.bankaccountservice.repositories.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

@SpringBootApplication
public class BankAccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankAccountServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(BankAccountRepository bankAccountRepository) {
        return args -> IntStream.range(0, 10).forEach(index -> {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            AccountType accountType = random.nextBoolean()
                    ? AccountType.CURRENT_ACCOUNT
                    : AccountType.SAVING_ACCOUNT;
            double initialBalance = 1000.0 + random.nextDouble(90000.0);

            BankAccount account = BankAccount.builder()
                    .id(UUID.randomUUID().toString())
                    .type(accountType)
                    .balance(initialBalance)
                    .createAt(new Date())
                    .currency("MAD")
                    .build();
            bankAccountRepository.save(account);
        });
    }
}
