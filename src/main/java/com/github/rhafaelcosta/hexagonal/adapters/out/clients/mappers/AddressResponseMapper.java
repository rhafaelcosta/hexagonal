package com.github.rhafaelcosta.hexagonal.adapters.out.clients.mappers;

import com.github.rhafaelcosta.hexagonal.adapters.out.clients.responses.AddressResponse;
import com.github.rhafaelcosta.hexagonal.application.core.domain.Address;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressResponseMapper {

    Address toAddress(AddressResponse addressResponse);
}
