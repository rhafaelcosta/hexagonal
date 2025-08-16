package com.github.rhafaelcosta.hexagonal.adapters.out;

import com.github.rhafaelcosta.hexagonal.adapters.out.repositories.CustomerRepository;
import com.github.rhafaelcosta.hexagonal.application.ports.out.DeleteCustomerByIdOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DeleteCustomerByIdAdapter implements DeleteCustomerByIdOutputPort {

    private final CustomerRepository customerRepository;

    @Override
    public void delete(String id) {
        this.customerRepository.deleteById(id);
    }

}
