package com.github.rhafaelcosta.hexagonal.application.ports.in;

import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;

public interface InsertCustomerInputPort {

    void insert(Customer customer, String zipCode);

}
