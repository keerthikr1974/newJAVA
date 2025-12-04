package com.jspiders.object;
class user extends Object{
private int userId;
private int age;
private String name;
private String email;
private long phone;
private char gender;

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    @Override
    public int hashCode(){
        return this.userId;
    }

    @Override
    public String toString(){
        return "Name : "+this.name + " age : "+this.age + " phone No : "+ this.phone + " Email id : "+this.email +" gender : "+ this.age;
    }

    @Override
    public boolean equals(Object obj){
        user ref = (user) obj;
        if(ref.userId==this.userId){
            return true;
        }
        else{
            return false;
        }
    }
}
class mainclass2{
    public static void main(String[] args) {
        System.out.println("program starts...");
        System.out.println();

        user u1 = new user();
        u1.setUserId(1);
        u1.setName("Virat Kohli");
        u1.setAge(36);
        u1.setPhone(888888888);
        u1.setEmail("viratkohli18@gmail.com");
        u1.setGender('M');

        user u2 = new user();
        u2.setUserId(2);
        u2.setName("Rohit Sharma");
        u2.setAge(39);
        u2.setPhone(999999999);
        u2.setEmail("rohitsharma45@gmail.com");
        u2.setGender('M');

        int h1 = u1.hashCode();
        int h2 = u2.hashCode();
        boolean b1 = u1.equals(u2);
        String s1 = u1.toString();
        String s2 = u2.toString();

        System.out.println("h1 : "+h1);
        System.out.println("h2 : "+h2);
        System.out.println("b1 : "+b1);
        System.out.println("s1 : "+s1);
        System.out.println("s2 : "+s2);


        System.out.println();
        System.out.println("program ends...");
    }
}
