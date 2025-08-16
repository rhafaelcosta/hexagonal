package com.github.rhafaelcosta.hexagonal.application.core.usecase;

import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;
import com.github.rhafaelcosta.hexagonal.application.core.exceptions.ObjectNotFoundException;
import com.github.rhafaelcosta.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.out.FindCustomerByIdOutputPort;

public class FindCustomerByIdUseCase implements FindCustomerByIdInputPort {

    private final FindCustomerByIdOutputPort findCustomerByIdOutputPort;

    public FindCustomerByIdUseCase(FindCustomerByIdOutputPort findCustomerByIdOutputPort) {
        this.findCustomerByIdOutputPort = findCustomerByIdOutputPort;
    }

    @Override
    public Customer find(String id) {
        return findCustomerByIdOutputPort.find(id)
                .orElseThrow(() -> new ObjectNotFoundException("Customer not found!"));
    }
}
