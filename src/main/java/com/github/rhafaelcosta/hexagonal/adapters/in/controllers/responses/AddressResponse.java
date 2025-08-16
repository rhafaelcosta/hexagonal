package com.github.rhafaelcosta.hexagonal.adapters.in.controllers.responses;

import lombok.Data;

@Data
public class AddressResponse {

    private String city;
    private String state;
    private String street;

}
