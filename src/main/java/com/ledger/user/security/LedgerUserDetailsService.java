package com.ledger.user.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ledger.user.model.User;
import com.ledger.user.repository.UserRepository;

@Service
public class LedgerUserDetailsService implements UserDetailsService {
 
    private final UserRepository userRepository;
 
    public LedgerUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
 
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Assume: entidade com username, password (hash BCrypt), role (enum ADMIN/OPERATOR), active (boolean)
        var user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
 
        return User.withUsername(user.getUsername())
            .password(user.getPassword())
            .roles(user.getRole().name()) // vira ROLE_ADMIN / ROLE_OPERATOR
            .disabled(!user.isActive())   // soft delete impede login
            .build();
    }
}