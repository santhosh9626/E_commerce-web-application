package com.example.e_commerce.controller_page;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.e_commerce.agent_page.customer;
import com.example.e_commerce.agent_page.productagent;
import com.example.e_commerce.entity_page.user;

@Controller
public class admin {

    @RequestMapping("home")
    String buyers(){
        return "login";
    }
    @RequestMapping("user/view")
    String viewproduct(){
      return"login";
    }
    @Autowired
    customer c;

    @GetMapping("createuser")
    String getMethodName() {
    return "signup";
    }

    @RequestMapping("user")
    String customers(@RequestParam("phone_no")String phone_no,@RequestParam("email")String email,@RequestParam("password")String password,Model m){
      user v=new user();
      v.setPhone_no(phone_no);
      v.setEmail(email);
      v.setPassword(password);
      c.save(v);
      return "product";
    }

    @Autowired
    productagent p;


    @GetMapping("olduser")
    String newusers(@RequestParam("email")String email,@RequestParam("password")String password,Model m ){
      user u=c.findByEmailAndPassword(email, password);
      if(u!=null){
      m.addAttribute("user",u);
      m.addAttribute("all",p.findAll());
        return "cart";
      }
      else{
        m.addAttribute("wrong","invalid password");
        return"error";
      }
    }

    
}
