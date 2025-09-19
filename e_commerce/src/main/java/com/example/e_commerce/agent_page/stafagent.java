package com.example.e_commerce.agent_page;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.e_commerce.entity_page.staff;


public interface stafagent extends JpaRepository<staff, Integer> {
    staff findByEmail(String email);
    List<staff> findByEmailAndPassword(String email, String password);
    // List<Staff> findByEmailAndPassword(String email, String password);


}
