package com.bank.application.infrastructure.config;

import com.bank.application.application.service.AccountApplicationService;
import com.bank.application.infrastructure.adapter.out.persistence.InMemoryAccountRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public InMemoryAccountRepository accountRepository() {
        return new InMemoryAccountRepository();
    }

    @Bean
    public AccountApplicationService accountApplicationService(InMemoryAccountRepository repository) {
        return new AccountApplicationService(repository);
    }
}