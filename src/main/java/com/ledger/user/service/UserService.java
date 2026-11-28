package com.ledger.user.service;

import org.springframework.stereotype.Service;

import com.ledger.user.repository.UserRepository;

@Service
public class UserService {
    private UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }
}
