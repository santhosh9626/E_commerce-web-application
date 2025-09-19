package com.example.e_commerce.entity_page;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class myproducts {
  @Id

  int product_id;
  String productname;
  String product_price;
  String description;
  String product_qty;
  LocalDate expiredate;
  String image_upload;
  String image_path;

 
  public int getProduct_id() {
    return product_id;
  }
  public void setProduct_id(int product_id) {
    this.product_id = product_id;
  }
  public String getProductname() {
    return productname;
  }
  public void setProductname(String productname) {
    this.productname = productname;
  }
  public String getProduct_price() {
    return product_price;
  }
  public void setProduct_price(String product_price) {
    this.product_price = product_price;
  }
  public String getDescription() {
    return description;
  }
  public void setDescription(String description) {
    this.description = description;
  }
  public String getProduct_qty() {
    return product_qty;
  }
  public void setProduct_qty(String product_qty) {
    this.product_qty = product_qty;
  }
  public LocalDate getExpiredate() {
    return expiredate;
  }
  public void setExpiredate(LocalDate expiredate) {
    this.expiredate = expiredate;
  }
  public String getImage_upload() {
    return image_upload;
  }
  public void setImage_upload(String image_upload) {
    this.image_upload = image_upload;
  }
  public String getImage_path() {
    return image_path;
  }
  public void setImage_path(String image_path) {
    this.image_path = image_path;
  }

}
