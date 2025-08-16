package com.github.rhafaelcosta.hexagonal.application.ports.in;

import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;

public interface UpdateCustomerInputPort {

    void update(Customer customer, String zipCode);

}
