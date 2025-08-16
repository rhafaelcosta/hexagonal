package com.github.rhafaelcosta.hexagonal.configs;

import com.github.rhafaelcosta.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import com.github.rhafaelcosta.hexagonal.adapters.out.InsertCustomerAdapter;
import com.github.rhafaelcosta.hexagonal.adapters.out.SendCpfValidationAdapter;
import com.github.rhafaelcosta.hexagonal.application.core.usecase.InsertCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InsertCustomerConfig {

    @Bean
    public InsertCustomerUseCase insertCustomerUseCase(
            InsertCustomerAdapter insertCustomerAdapter,
            SendCpfValidationAdapter sendCpfValidationAdapter,
            FindAddressByZipCodeAdapter findAddressByZipCodeAdapter
    ) {
        return new InsertCustomerUseCase(insertCustomerAdapter, findAddressByZipCodeAdapter, sendCpfValidationAdapter);
    }

}
