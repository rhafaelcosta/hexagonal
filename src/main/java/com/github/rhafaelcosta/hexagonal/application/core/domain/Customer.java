package com.github.rhafaelcosta.hexagonal.application.core.domain;

public class Customer {

    private String id;

    private String name;

    private Address address;

    private String cpf;

    private Boolean validCPF;

    public Customer() {
        this.validCPF = false;
    }

    public Customer(String id, String name, Address address, String cpf, Boolean validCPF) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.cpf = cpf;
        this.validCPF = validCPF;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Boolean getValidCPF() {
        return validCPF;
    }

    public void setValidCPF(Boolean validCPF) {
        this.validCPF = validCPF;
    }
}
