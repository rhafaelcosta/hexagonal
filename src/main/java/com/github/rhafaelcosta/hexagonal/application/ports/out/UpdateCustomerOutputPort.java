package com.github.rhafaelcosta.hexagonal.application.ports.out;

import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;

public interface UpdateCustomerOutputPort {

    void update(Customer customer);

}
