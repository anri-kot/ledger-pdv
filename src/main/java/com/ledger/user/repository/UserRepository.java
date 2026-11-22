package com.ledger.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ledger.user.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
