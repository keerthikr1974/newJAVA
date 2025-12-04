package com.jspiders.ecom.dto;

import java.util.ArrayList;
import java.util.Scanner;

class product{
    private String Pname;
    private int Pid;
    private  int Pprice;

    public String getPname() {
        return Pname;
    }

    public void setPname(String pname) {
        Pname = pname;
    }

    public int getPid() {
        return Pid;
    }

    public void setPid(int pid) {
        Pid = pid;
    }

    public int getPprice() {
        return Pprice;
    }

    public void setPprice(int pprice) {
        Pprice = pprice;
    }
}

public class mainclass1 {
    public static void main(String[] args) {
        System.out.println("program starts..");
        System.out.println();

        ProductService ps = new ProductService();
        product p1 = new product();

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the product name");
        String name = sc.next();
        p1.setPname(name);

        System.out.println("enter the product price");
        int price = sc.nextInt();
        p1.setPprice(price);

        System.out.println("enter the product id");
        int id = sc.nextInt();
        p1.setPid(id);

        ps.addProduct(p1);
        ps.getProduct(0);
//        ps.updatePrice(0,18000);
//        ps.getProduct(0);

        ProductService2 ps2 = new ProductService2();
        product p2 = new product();

        Scanner sc1 = new Scanner(System.in);
        System.out.println("enter the product name");
        String name2 = sc.next();
        p2.setPname(name2);

        System.out.println("enter the product price");
        int price2 = sc.nextInt();
        p2.setPprice(price2);

        System.out.println("enter the product id");
        int id2 = sc.nextInt();
        p2.setPid(id2);

        ps2.addProduct2(p2);
        ps2.getProduct2(0);
//        ps2.updateProductPrice2(0,18000);
//        ps2.getProduct2(0);


        System.out.println("program ends..");
    }
}
class ProductService{
    private product[] productdetails = new product[5];
    private int currentindex = 0;

    public void addProduct(product info) {
        if (currentindex <= productdetails.length - 1) {
            productdetails[currentindex] = info;
            currentindex++;
            System.out.println("product added");
        } else {
            System.out.println("array is full cant add more students");
        }
    }

    public void getProduct(int index) {
        if (index >= 0 && index <= productdetails.length - 1 && productdetails[index] != null) {
            System.out.println("product name : " + productdetails[index].getPname());
            System.out.println("product id : " + productdetails[index].getPid());
            System.out.println("product price : " + productdetails[index].getPprice());
            System.out.println();
        } else {
            System.out.println("invalid index");
        }
    }

    public void updateName(int index, String newName) {
        if (index >= 0 && index <= productdetails.length - 1 && productdetails[index] != null) {
            System.out.println("name updated");
            productdetails[index].setPname(newName);
        } else {
            System.out.println("invalid index");
        }
    }

    public void updateId(int index, int newId) {
        if (index >= 0 && index <= productdetails.length - 1 && productdetails[index] != null) {
            System.out.println("product id updated");
            productdetails[index].setPid(newId);
        } else {
            System.out.println("invalid index");
        }
    }


    public void updatePrice(int index, int newPrice) {
        if (index >= 0 && index <= productdetails.length - 1 && productdetails[index] != null) {
            System.out.println("price updated");
            productdetails[index].setPprice(newPrice);
        } else {
            System.out.println("invalid index");
        }
    }

    public void deleteUser(int index) {
        if (index >= 0 && index <= productdetails.length - 1) {
            productdetails[index]=null;
            System.out.println("user deleted");
        } else {
            System.out.println("invalid index");
        }
    }
}

class ProductService2
{
    private ArrayList<product> a1 = new ArrayList<product>();

    public void addProduct2(product productinfo){
        a1.add(productinfo);
        System.out.println("Product added");
    }

    public void getProduct2(int index){
        System.out.println("Name  : "+a1.get(index).getPname());
        System.out.println("product id : "+a1.get(index).getPid());
        System.out.println("poduct price:"+a1.get(index).getPprice());
    }

    public void updateProductName2(int index, String newName){
        a1.get(index).setPname(newName);
        System.out.println("product name updated");
    }

    public void updateProductid2(int index,int newId){
        a1.get(index).setPid(newId);
        System.out.println("product id updated");
    }

    public void updateProductPrice2(int index, int newPrice){
        a1.get(index).setPprice(newPrice);
        System.out.println("product price updated");
    }

    public void deleteStudent(int index){
            a1.remove(index);
        System.out.println("product deleted");
    }
}

