package com.github.rhafaelcosta.hexagonal.adapters.in.consumers;

import com.github.rhafaelcosta.hexagonal.adapters.in.consumers.mappers.CustomerMessageMapper;
import com.github.rhafaelcosta.hexagonal.adapters.in.consumers.message.CustomerMessage;
import com.github.rhafaelcosta.hexagonal.application.ports.in.UpdateCustomerInputPort;
import lombok.AllArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ReceiveValidatedCpfConsumer {

    private final CustomerMessageMapper customerMessageMapper;
    private final UpdateCustomerInputPort updateCustomerInputPort;

    @KafkaListener(topics = "tp-cpf-validated", groupId = "rhafaelcosta")
    public void receive(CustomerMessage customerMessage) {
        var customer = customerMessageMapper.toCustomer(customerMessage);
        updateCustomerInputPort.update(customer, customerMessage.getZipCode());
    }

}
