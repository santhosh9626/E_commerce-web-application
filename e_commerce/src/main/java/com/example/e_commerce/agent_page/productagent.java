package com.example.e_commerce.agent_page;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.e_commerce.entity_page.myproducts;


public interface productagent extends JpaRepository<myproducts,Integer> {

   List<myproducts> findByProductname(String productname);


}
