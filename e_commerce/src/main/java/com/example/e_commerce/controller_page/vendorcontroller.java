package com.example.e_commerce.controller_page; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.e_commerce.agent_page.vendoragent;
import com.example.e_commerce.agent_page.vendornewagent;
import com.example.e_commerce.entity_page.vendoradd;
import com.example.e_commerce.entity_page.vendors;

@Controller
public class vendorcontroller {
  @RequestMapping("vendors")
   String welcome(){
    return"vendor";
  }
  @RequestMapping("addvendor")
   String add(){
    return"vendorlist";
  }
  @RequestMapping("viewvendor")
  String view(){
    return"vendorlistnew";
  }
  @Autowired
  vendoragent s;


  @RequestMapping("newvendor")
    String vendors(@RequestParam("brand")String brand,@RequestParam("productname")String productname,@RequestParam("vendorname")String vendorname,
    @RequestParam("price")int price,@RequestParam("email")String email,@RequestParam("password")String password,Model m){
      vendors v=new vendors();
      v.setBrand(brand);
      v.setProductname(productname);
      v.setVendorname(vendorname);
      v.setPrice(price);
      v.setEmail(email);
      v.setPassword(password);
      s.save(v);
      return "redirect:/world";
    }

    @RequestMapping("world")
    String allproduct(Model m){
     m.addAttribute("all", s.findAll());
     return"cart";
    }

    @Autowired
    vendornewagent k;
      
    
  @RequestMapping("oldvendor")
    String allvendors(@RequestParam("productname")String productname,@RequestParam("vendorname")String vendorname,
    @RequestParam("price")int price,@RequestParam("vendorqty")int vendorqty,Model m){
      vendoradd a=new vendoradd();
      a.setProductname(productname);
      a.setVendorname(vendorname);
      a.setPrice(price);
      a.setVendorqty(vendorqty);
      k.save(a);
      return "redirect:/vendorworld";
    }
    
   @RequestMapping("vendorworld")
    String allvendorproducts(Model m){
     m.addAttribute("all", k.findAll());
     return"cart";
    }

    @GetMapping("/vendorlogins")
    String vendorlogin(@RequestParam("email")String email,@RequestParam("password")String password,Model m ){
       vendors u=s.findByEmailAndPassword(email, password);
      if(u!=null){
        return "vendorlistnew";
      }
      else{
        m.addAttribute("wrong","invalid password");
        return"error";
      }
    }

}
