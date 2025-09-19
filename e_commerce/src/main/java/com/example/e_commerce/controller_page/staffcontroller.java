package com.example.e_commerce.controller_page;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.e_commerce.agent_page.stafagent;
import com.example.e_commerce.entity_page.staff;


@Controller
public class staffcontroller {
   @RequestMapping("stafin")
    String buyers(){
        return "staflogin";
    }

    @RequestMapping("stafs/view")
    String viewproduct(){
      return"staflogin";
    }
    @Autowired
    stafagent v;


    @GetMapping("createstaf")
    String getMethodName() {
    return "staffsignup";
    }


    @RequestMapping("stafer")
    String staffs(@RequestParam("staff_id") int staff_id ,@RequestParam("email")String email,@RequestParam("password")String password,@RequestParam("role") String role,Model m){
      staff k=new staff();
      k.setStaff_id(staff_id);
      k.setEmail(email);
      k.setPassword(password);
      k.setRole(role);
      v.save(k);
      return "redirect:/staf";
    }
    
    @RequestMapping("staf")
    String allproduct(Model m){
     m.addAttribute("save", v.findAll());
     return"stafsave";
    }

    @GetMapping("oldstaf")
    String oldstaf(@RequestParam("email")String email,@RequestParam("password")String password,Model m){
    List<staff>n=v.findByEmailAndPassword(email, password);
     if(n!=null){
      m.addAttribute("save", v.findAll());
      return "stafsave";
     }
     else{
        m.addAttribute("wrong","invalid password");
        return"error";
     }
       
    }
    @GetMapping("/removeStaff/{staff_id}")
    String removestaff(@PathVariable int staff_id){
     v.deleteById(staff_id);
    return "redirect:/stafsave";
  }
   
}
