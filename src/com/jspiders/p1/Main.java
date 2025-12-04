package com.jspiders.p1;

interface AdminFeatures{
    public void adduser();
    public void deleteuser();
    public void addMovies();
    public void blockuser();
}
interface FreeuserFeatures{
    public void Watchfree();
}
interface PaiduserFeatures{
    public void Watchpaid();
}
interface ads{
    public void Showads();
}
abstract class user{
    private String username;
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    abstract public void signup();
    abstract public void login();
}

class Admin extends user implements AdminFeatures{
    @Override
    public void adduser(){
        System.out.println("adduser() of Adminfeatures overriden in Admin");
    }
    @Override
    public void deleteuser(){
        System.out.println("deleteuser() of Adminfeatures overriden in Admin");
    }
    @Override
    public void addMovies(){
        System.out.println("addMovies() of Adminfeatures overriden in Admin");
    }
    @Override
    public void blockuser(){
        System.out.println("blockuser() of Adminfeatures overriden in Admin");
    }
    @Override
    public void signup(){
        System.out.println("signup() of user overriden in Admin");
    }
    @Override
    public void login(){
        System.out.println("login() of user overriden in Admin");
    }
}

class Freeuser extends user implements FreeuserFeatures,ads{
    @Override
    public void Watchfree(){
        System.out.println("watchfree() of FreeuserFeatures overriden in Freeuser");
    }
    @Override
    public void Showads(){
        System.out.println("Showads() of FreeuserFeatures overriden in Freeuser");
    }
    @Override
    public void signup(){
        System.out.println("signup() of user overriden in Freeuser");
    }
    @Override
    public void login(){
        System.out.println("login() of user overriden in Freeuser");
    }
}

class Paiduser extends user implements PaiduserFeatures,FreeuserFeatures{
    @Override
    public void Watchpaid(){
        System.out.println("watchpaid() of FreeuserFeatures overriden in Paiduser");
    }
    @Override
    public void Watchfree(){
        System.out.println("watchfree() of FreeuserFeatures overriden in paiduser");
    }
    @Override
    public void signup(){
        System.out.println("signup() of user overriden in Paiduser");
    }
    @Override
    public void login(){
        System.out.println("login() of user overriden in Paiduser");
    }
}

class Manager{
    public static user getUserObject(String str){
        if(str.equals("Admin"))
            return new Admin();

        else if(str.equals("Free"))
            return new Freeuser();

        else {
            return new Paiduser();
        }
    }
}
public class Main {
    public static void main(String[] args) {
        user u1 = Manager.getUserObject("Admin");
        u1.login();

        u1.setUsername("admin");
        u1.setPassword("admin123");
        System.out.println(u1.getUsername());
        System.out.println(u1.getPassword());

    }
}

