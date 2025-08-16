package com.github.rhafaelcosta.hexagonal.configs;

import com.github.rhafaelcosta.hexagonal.adapters.out.DeleteCustomerByIdAdapter;
import com.github.rhafaelcosta.hexagonal.application.core.usecase.DeleteCustomerByIdUseCase;
import com.github.rhafaelcosta.hexagonal.application.core.usecase.FindCustomerByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeleteCustomerByIdConfig {

    @Bean
    public DeleteCustomerByIdUseCase deleteCustomerByIdUseCase(
            FindCustomerByIdUseCase findCustomerByIdUseCase,
            DeleteCustomerByIdAdapter deleteCustomerByIdAdapter
    ) {
        return new DeleteCustomerByIdUseCase(findCustomerByIdUseCase, deleteCustomerByIdAdapter);
    }
}
