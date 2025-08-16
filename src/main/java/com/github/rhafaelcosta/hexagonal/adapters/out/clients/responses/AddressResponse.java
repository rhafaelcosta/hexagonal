package com.github.rhafaelcosta.hexagonal.adapters.out.clients.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressResponse {
    private String city;
    private String state;
    private String street;
}
