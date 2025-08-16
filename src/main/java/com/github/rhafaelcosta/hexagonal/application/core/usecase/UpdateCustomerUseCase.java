package com.github.rhafaelcosta.hexagonal.application.core.usecase;

import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;
import com.github.rhafaelcosta.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.in.UpdateCustomerInputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.out.UpdateCustomerOutputPort;

public class UpdateCustomerUseCase implements UpdateCustomerInputPort {

    private final UpdateCustomerOutputPort updateCustomerOutputPort;
    private final FindCustomerByIdInputPort findCustomerByIdInputPort;
    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;

    public UpdateCustomerUseCase(UpdateCustomerOutputPort updateCustomerOutputPort,
                                 FindCustomerByIdInputPort findCustomerByIdInputPort,
                                 FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort) {
        this.updateCustomerOutputPort = updateCustomerOutputPort;
        this.findCustomerByIdInputPort = findCustomerByIdInputPort;
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
    }

    @Override
    public void update(Customer customer, String zipCode) {
        this.findCustomerByIdInputPort.find(customer.getId());
        var address = this.findAddressByZipCodeOutputPort.find(zipCode);
        customer.setAddress(address);

        this.updateCustomerOutputPort.update(customer);
    }
}
