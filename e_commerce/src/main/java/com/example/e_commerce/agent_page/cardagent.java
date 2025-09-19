package com.example.e_commerce.agent_page;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.e_commerce.entity_page.cards;

public interface cardagent extends JpaRepository<cards,Integer > {
        // cards findByPhone_no(String name);
        // cards findByEmailAndPassword(String email,String password);
    List<cards> findByEmail(String email);

}
