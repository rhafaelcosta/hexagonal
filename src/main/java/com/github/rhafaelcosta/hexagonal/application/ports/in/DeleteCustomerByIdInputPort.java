package com.github.rhafaelcosta.hexagonal.application.ports.in;

public interface DeleteCustomerByIdInputPort {

    void delete(String id);
}
