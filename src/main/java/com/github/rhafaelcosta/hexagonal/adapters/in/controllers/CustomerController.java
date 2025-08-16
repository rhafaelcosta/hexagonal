package com.github.rhafaelcosta.hexagonal.adapters.in.controllers;

import com.github.rhafaelcosta.hexagonal.adapters.in.controllers.mappers.CustomerMapper;
import com.github.rhafaelcosta.hexagonal.adapters.in.controllers.requests.CustomerRequest;
import com.github.rhafaelcosta.hexagonal.adapters.in.controllers.responses.CustomerResponse;
import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;
import com.github.rhafaelcosta.hexagonal.application.ports.in.DeleteCustomerByIdInputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.in.InsertCustomerInputPort;
import com.github.rhafaelcosta.hexagonal.application.ports.in.UpdateCustomerInputPort;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("customers")
public class CustomerController {

    private final CustomerMapper customerMapper;
    private final InsertCustomerInputPort insertCustomerInputPort;
    private final UpdateCustomerInputPort updateCustomerInputPort;
    private final FindCustomerByIdInputPort findCustomerByIdInputPort;
    private final DeleteCustomerByIdInputPort deleteCustomerByIdInputPort;

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable String id) {
        var customer = findCustomerByIdInputPort.find(id);
        var response = customerMapper.toCustomerResponse(customer);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Void> insert(@Valid @RequestBody CustomerRequest request) {
        Customer customer = customerMapper.toCustomer(request);
        insertCustomerInputPort.insert(customer, request.getZipCode());

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Void> update(@PathVariable String id, @Valid @RequestBody CustomerRequest request) {
        Customer customer = customerMapper.toCustomer(request);
        customer.setId(id);
        updateCustomerInputPort.update(customer, request.getZipCode());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable String id) {
        this.deleteCustomerByIdInputPort.delete(id);

        return ResponseEntity.noContent().build();
    }

}
