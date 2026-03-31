package com.Cyberbullying_Detection_System.CDS.dto;

public class SignupRequest {

    private String name;
    private String email;
    private String phone;
    private String gender;

    public SignupRequest() {
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
    
    public String getPhone() {
        return phone;
    }

    public String getGender() {
        return gender;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}