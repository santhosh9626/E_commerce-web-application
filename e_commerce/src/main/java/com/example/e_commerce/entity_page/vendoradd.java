package com.example.e_commerce.entity_page;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class vendoradd {
@Id
long id;
String productname;
String vendorname;
int price;
int vendorqty;
public long getId() {
    return id;
}
public void setId(long id) {
    this.id = id;
}
public String getProductname() {
    return productname;
}
public void setProductname(String productname) {
    this.productname = productname;
}
public String getVendorname() {
    return vendorname;
}
public void setVendorname(String vendorname) {
    this.vendorname = vendorname;
}
public int getPrice() {
    return price;
}
public void setPrice(int price) {
    this.price = price;
}
public int getVendorqty() {
    return vendorqty;
}
public void setVendorqty(int vendorqty) {
    this.vendorqty = vendorqty;
}

}
