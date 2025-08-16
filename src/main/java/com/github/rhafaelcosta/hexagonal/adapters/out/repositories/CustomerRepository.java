package com.github.rhafaelcosta.hexagonal.adapters.out.repositories;

import com.github.rhafaelcosta.hexagonal.adapters.out.repositories.entities.CustomerEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository<CustomerEntity, String> {
}
