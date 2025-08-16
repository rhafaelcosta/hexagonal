package com.github.rhafaelcosta.hexagonal.adapters.out;

import com.github.rhafaelcosta.hexagonal.adapters.out.repositories.CustomerRepository;
import com.github.rhafaelcosta.hexagonal.adapters.out.repositories.entities.CustomerEntity;
import com.github.rhafaelcosta.hexagonal.adapters.out.repositories.mappers.CustomerEntityMapper;
import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;
import com.github.rhafaelcosta.hexagonal.application.ports.out.UpdateCustomerOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UpdateCustomerAdapter implements UpdateCustomerOutputPort {

    private final CustomerRepository customerRepository;
    private final CustomerEntityMapper customerEntityMapper;

    @Override
    public void update(Customer customer) {
        CustomerEntity customerEntity = customerEntityMapper.toCustomerEntity(customer);
        customerRepository.save(customerEntity);
    }

}
