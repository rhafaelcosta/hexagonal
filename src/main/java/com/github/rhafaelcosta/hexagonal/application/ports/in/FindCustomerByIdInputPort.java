package com.github.rhafaelcosta.hexagonal.application.ports.in;

import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;

public interface FindCustomerByIdInputPort {

    Customer find(String id);
}
