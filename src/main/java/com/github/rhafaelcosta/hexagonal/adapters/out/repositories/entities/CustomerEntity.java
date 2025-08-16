package com.github.rhafaelcosta.hexagonal.adapters.out.repositories.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Data
@Document(collection = "customers")
public class CustomerEntity {

    @Id
    private String id = UUID.randomUUID().toString();

    private String name;

    private AddressEntity address;

    private String cpf;

    private Boolean validCPF;

}
