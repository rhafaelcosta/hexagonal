package com.github.rhafaelcosta.hexagonal.application.ports.out;

public interface SendCpfForValidationOutputPort {

    public void send(String cpf);

}
