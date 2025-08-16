package com.github.rhafaelcosta.hexagonal.configs;

import com.github.rhafaelcosta.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import com.github.rhafaelcosta.hexagonal.adapters.out.UpdateCustomerAdapter;
import com.github.rhafaelcosta.hexagonal.application.core.usecase.FindCustomerByIdUseCase;
import com.github.rhafaelcosta.hexagonal.application.core.usecase.UpdateCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UpdateCustomerConfig {

    @Bean
    UpdateCustomerUseCase updateCustomerUseCase(
            UpdateCustomerAdapter updateCustomerAdapter,
            FindCustomerByIdUseCase findCustomerByIdUseCase,
            FindAddressByZipCodeAdapter findAddressByZipCodeAdapter
    ) {
        return new UpdateCustomerUseCase(
                updateCustomerAdapter,
                findCustomerByIdUseCase,
                findAddressByZipCodeAdapter
        );
    }
}
