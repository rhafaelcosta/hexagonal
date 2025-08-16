package com.github.rhafaelcosta.hexagonal.adapters.out;

import com.github.rhafaelcosta.hexagonal.adapters.out.clients.FindAddressByZipCodeClient;
import com.github.rhafaelcosta.hexagonal.adapters.out.clients.mappers.AddressResponseMapper;
import com.github.rhafaelcosta.hexagonal.application.core.domain.Address;
import com.github.rhafaelcosta.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FindAddressByZipCodeAdapter implements FindAddressByZipCodeOutputPort {

    private final AddressResponseMapper addressResponseMapper;
    private final FindAddressByZipCodeClient findAddressByZipCodeClient;

    @Override
    public Address find(String zipCode) {
        var addressResponse = findAddressByZipCodeClient.find(zipCode);
        return addressResponseMapper.toAddress(addressResponse);
    }

}
