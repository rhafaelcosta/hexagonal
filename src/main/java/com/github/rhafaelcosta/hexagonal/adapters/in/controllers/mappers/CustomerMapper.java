package com.github.rhafaelcosta.hexagonal.adapters.in.controllers.mappers;

import com.github.rhafaelcosta.hexagonal.adapters.in.controllers.requests.CustomerRequest;
import com.github.rhafaelcosta.hexagonal.adapters.in.controllers.responses.CustomerResponse;
import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "validCPF", ignore = true)
    Customer toCustomer(CustomerRequest request);

    CustomerResponse toCustomerResponse(Customer customer);
}
