package com.example.e_commerce.controller_page;

import java.io.File;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.e_commerce.agent_page.cardagent;
import com.example.e_commerce.agent_page.customer;
import com.example.e_commerce.agent_page.productagent;
import com.example.e_commerce.entity_page.cards;
import com.example.e_commerce.entity_page.myproducts;
import com.example.e_commerce.entity_page.user;
@Controller
public class allproduct{

    @RequestMapping("products")
    String viewproduct(){
        return "productlist";
    }

     private final String upload_imag = System.getProperty("user.dir") + File.separator + "img_uploads" + File.separator;

     @Autowired
     productagent s;

     @PostMapping("/upload")
      String uploadProduct(@RequestParam("file") MultipartFile file, 
      @RequestParam("product_id") int product_id,
      @RequestParam("productname") String productname,
      @RequestParam("product_price") String product_price,
      @RequestParam("description") String description,
      @RequestParam("product_qty") String product_qty,
      Model m) {

        try {
            if(!file.isEmpty()){
            File dir = new File(upload_imag);
             if(!dir.exists()) dir.mkdirs();
             String image_upload=Paths.get(file.getOriginalFilename()).getFileName().toString();
             String image_path=upload_imag+image_upload;

            
            file.transferTo(new File(image_path));

             myproducts p=new myproducts();
             p.setProduct_id(product_id);
             p.setProductname(productname);
             p.setProduct_price(product_price);
             p.setDescription(description);
             p.setProduct_qty(product_qty);
             p.setImage_upload(image_upload);
             p.setImage_path(image_path);
             p.setExpiredate(LocalDate.now());
             s.save(p);


             m.addAttribute("image_upload", image_upload);
             return "productlist";
            }
        } 
        catch (Exception e) {
         e.printStackTrace();
         m.addAttribute("message", "upload failed"+e.getMessage());
        }
        return "error";

    }
    
    @RequestMapping("buyers")
    String allproduct(Model m){
     m.addAttribute("all", s.findAll());
     return"cart";
    }

    @GetMapping("/search")
    public String getMethodName(@RequestParam("productname") String productname,Model m) {
        List<myproducts> p = s.findByProductname("burger");
        System.out.println(p);
         m.addAttribute("all",s.findByProductname(productname));
        return "cart";
    }
    

    @Autowired
    cardagent k;

    @Autowired
    customer c;

    @Autowired
    EmailService l;

    @RequestMapping("addcard")
    String addcart(@RequestParam int id,String productname,String product_qty,String phone_no,String useremail,Model m){
    myproducts my=s.findById(id).orElseThrow(null);
    user ua=c.findByEmail(useremail);
     cards ca=new cards();
     System.out.println("name"+my.getProductname());
     ca.setProductname(my.getProductname());
     ca.setProduct_qty(my.getProduct_qty());
     ca.setEmail(useremail);
     ca.setPhone_no(ua.getPhone_no());
     k.save(ca);
     m.addAttribute("email", k.findByEmail(useremail));
     m.addAttribute("msg", "you product added");
     return "added";
    }

   
    @RequestMapping("/mycard")
    String mycards(@RequestParam String useremail,Model s){
        s.addAttribute("cartList", k.findByEmail(useremail));
        return  "myproductsave";
    }


   @GetMapping("/removeProduct/{id}")
    String removeproduct(@PathVariable int id,Model s){
     k.deleteById(id);
    return "redirect:/myproductsave";
   }

    @RequestMapping("/email")
    public String buynow(@RequestParam("useremail") String useremail,
        @RequestParam("productname") String productname,
        Model s) { 
        l.sendEmail(useremail, "Hi" + productname, "Successfully ordered!");
        return "buy"; 
    }
}








