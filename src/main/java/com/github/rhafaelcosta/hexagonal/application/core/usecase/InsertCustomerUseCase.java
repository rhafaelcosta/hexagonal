package com.github.rhafaelcosta.hexagonal.application.core.usecase;

import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;
import com.github.rhafaelcosta.hexagonal.application.ports.in.InsertCustomerInputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.out.InsertCustomerOutputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.out.SendCpfForValidationOutputPort;

public class InsertCustomerUseCase implements InsertCustomerInputPort {

    private final InsertCustomerOutputPort insertCustomerOutputPort;
    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;
    private final SendCpfForValidationOutputPort sendCpfForValidationOutputPort;

    public InsertCustomerUseCase(InsertCustomerOutputPort insertCustomerOutputPort,
                                 FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort,
                                 SendCpfForValidationOutputPort sendCpfForValidationOutputPort) {
        this.insertCustomerOutputPort = insertCustomerOutputPort;
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        this.sendCpfForValidationOutputPort = sendCpfForValidationOutputPort;
    }

    @Override
    public void insert(Customer customer, String zipCode) {
        var address = this.findAddressByZipCodeOutputPort.find(zipCode);
        customer.setAddress(address);

        this.insertCustomerOutputPort.insert(customer);
        this.sendCpfForValidationOutputPort.send(customer.getCpf());
    }
}
