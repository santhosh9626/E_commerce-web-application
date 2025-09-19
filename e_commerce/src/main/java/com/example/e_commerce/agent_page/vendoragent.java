package com.example.e_commerce.agent_page;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.e_commerce.entity_page.vendors;

public interface vendoragent extends JpaRepository<vendors, Integer> {
   vendors findByEmailAndPassword(String email, String password);
}
