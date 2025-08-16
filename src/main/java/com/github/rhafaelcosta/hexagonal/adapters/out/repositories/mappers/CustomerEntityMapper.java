package com.github.rhafaelcosta.hexagonal.adapters.out.repositories.mappers;

import com.github.rhafaelcosta.hexagonal.adapters.out.repositories.entities.CustomerEntity;
import com.github.rhafaelcosta.hexagonal.application.core.domain.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerEntityMapper {

    CustomerEntity toCustomerEntity(Customer customer);

    Customer toCustomer(CustomerEntity customerEntity);
}
