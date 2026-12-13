package com.example.cpp_projrct;

public class Feedbackdata {
    String name,mobile,email,msg;

    public Feedbackdata(String name, String mobile, String email, String msg) {
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.msg = msg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
