package com.example.e_commerce.agent_page;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.e_commerce.entity_page.user;


public interface customer extends JpaRepository<user, String> {
    user findByEmail(String email);
    user findByEmailAndPassword(String email, String password);

}
