package com.github.rhafaelcosta.hexagonal.adapters.in.controllers.responses;

import lombok.Data;

@Data
public class CustomerResponse {

    private String id;
    private String cpf;
    private String name;
    private Boolean validCPF;
    private AddressResponse address;

}
