package com.example.e_commerce.entity_page;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class cards {
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY)
   int id;
   String productname;
   String product_qty;
   String phone_no;
   String email;
   public int getId() {
    return id;
   }
   public void setId(int id) {
    this.id = id;
   }
   public String getProductname() {
    return productname;
   }
   public void setProductname(String productname) {
    this.productname = productname;
   }
   public String getProduct_qty() {
    return product_qty;
   }
   public void setProduct_qty(String product_qty) {
    this.product_qty = product_qty;
   }
   public String getPhone_no() {
    return phone_no;
   }
   public void setPhone_no(String phone_no) {
    this.phone_no = phone_no;
   }
   public String getEmail() {
    return email;
   }
   public void setEmail(String email) {
    this.email = email;
   }

}
