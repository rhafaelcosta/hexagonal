package com.github.rhafaelcosta.hexagonal.application.ports.out;

import com.github.rhafaelcosta.hexagonal.application.core.domain.Address;

public interface FindAddressByZipCodeOutputPort {

    Address find(String zipCode);
}
