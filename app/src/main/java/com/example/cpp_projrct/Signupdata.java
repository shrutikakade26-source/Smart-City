package com.example.cpp_projrct;

public class Signupdata {
    String name,pass,contact,email;

    public Signupdata(String name, String pass, String contact, String email) {
        this.name = name;
        this.pass = pass;
        this.contact = contact;
        this.email = email;
    }

    public Signupdata(String n, String p) {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
