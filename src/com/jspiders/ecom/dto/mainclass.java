package com.jspiders.ecom.dto;

import java.util.ArrayList;
import java.util.Scanner;

class user{
    private String name;
    private int Number;
    private  char grade;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return Number;
    }

    public void setNumber(int Number) {
        this.Number = Number;
    }

    public char getGrade() {
        return grade;
    }

    public void setGrade(char grade) {
        this.grade = grade;
    }
}

public class mainclass {
    public static void main(String[] args) {
        System.out.println("program starts..");
        System.out.println();

        userService us = new userService();
        user u1 = new user();

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the player name");
        String name = sc.next();
        u1.setName(name);

        System.out.println("enter the jersey no");
        int jersey = sc.nextInt();
        u1.setNumber(jersey);

        System.out.println("enter the Grade");
        char grade = sc.next().charAt(0);
        u1.setGrade(grade);

        us.addUser(u1);
        us.getUser(0);
        us.updateJersey(0,18);
        us.getUser(0);

        UserService2 us2 = new UserService2();
        user u2 = new user();

        Scanner sc2 = new Scanner(System.in);
        System.out.println("enter the player name");
        String name2 = sc.next();
        u1.setName(name2);

        System.out.println("enter the jersey no");
        int jersey2 = sc.nextInt();
        u1.setNumber(jersey2);

        System.out.println("enter the Grade");
        char grade2 = sc.next().charAt(0);
        u1.setGrade(grade2);

        us2.addPlayer(u1);
        us2.getPlayer(0);
        us2.updatePlayerGrade(0,'A');
        us2.getPlayer(0);


        System.out.println("program ends..");
    }
}
class userService {
    private user[] userdetails = new user[5];
    private int currentindex = 0;

    public void addUser(user userinfo) {
        if (currentindex <= userdetails.length - 1) {
            userdetails[currentindex] = userinfo;
            currentindex++;
            System.out.println("player added");
        } else {
            System.out.println("array is full cant add more players");
        }
    }

    public void getUser(int index) {
        if (index >= 0 && index <= userdetails.length - 1 && userdetails[index] != null) {
            System.out.println("name : " + userdetails[index].getName());
            System.out.println("jersey no : " + userdetails[index].getNumber());
            System.out.println("Grade : " + userdetails[index].getGrade());
            System.out.println();
        } else {
            System.out.println("invalid index");
        }
    }

    public void updateName(int index, String newName) {
        if (index >= 0 && index <= userdetails.length - 1 && userdetails[index] != null) {
            userdetails[index].setName(newName);
            System.out.println("name updated");
        } else {
            System.out.println("invalid index");
        }
    }

    public void updateJersey(int index, int newJersey) {
        if (index >= 0 && index <= userdetails.length - 1 && userdetails[index] != null) {
            userdetails[index].setNumber(newJersey);
            System.out.println("Jersey no updated");
        } else {
            System.out.println("invalid index");
        }
    }


    public void updateGrade(int index, char newGrade) {
        if (index >= 0 && index <= userdetails.length - 1 && userdetails[index] != null) {
            userdetails[index].setGrade(newGrade);
            System.out.println("Grade updated");
        } else {
            System.out.println("invalid index");
        }
    }

    public void deleteUser(int index) {
        if (index >= 0 && index <= userdetails.length - 1) {
            userdetails[index] = null;
            System.out.println("user deleted");
        } else {
            System.out.println("invalid index");
        }
    }
}
    class UserService2 {
        private ArrayList<user> a1 = new ArrayList<user>();

        public void addPlayer(user userinfo) {
            a1.add(userinfo);
            System.out.println("Player added");
        }

        public void getPlayer(int index) {
            System.out.println("Name  : " + a1.get(index).getName());
            System.out.println("Jersey no : " + a1.get(index).getNumber());
            System.out.println("Grade :" + a1.get(index).getGrade());
        }

        public void updatePlayerName(int index, String newName) {
            a1.get(index).setName(newName);
            System.out.println("player name updated");
        }

        public void updatePlayerJersey(int index, int newJersey) {
            a1.get(index).setNumber(newJersey);
            System.out.println("player jersey updated");
        }

        public void updatePlayerGrade(int index, char Grade) {
            a1.get(index).setGrade(Grade);
            System.out.println("player grade updated");
        }

        public void deletePlayer(int index){
            a1.remove(index);
            System.out.println("student deleted");
        }
    }