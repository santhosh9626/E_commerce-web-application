package com.example.e_commerce.entity_page;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class staff {
@Id
int staff_id;
String email;
String password;
String role;

public int getStaff_id() {
    return staff_id;
}
public void setStaff_id(int staff_id) {
    this.staff_id = staff_id;
}
public String getEmail() {
    return email;
}
public void setEmail(String email) {
    this.email = email;
}
public String getPassword() {
    return password;
}
public void setPassword(String password) {
    this.password = password;
}
public String getRole() {
    return role;
}
public void setRole(String role) {
    this.role = role;
}

}
