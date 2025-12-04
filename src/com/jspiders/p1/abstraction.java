package com.jspiders.p1;

interface database{
    public void create();
    public void read();
    public void update();
    public void delete();
}

class mysql implements database{
    @Override
    public void create(){
        System.out.println("this is over rided create method of mysql");
    }
    @Override
    public void read(){
        System.out.println("this is over rided read method of mysql");
    }
    @Override
    public void update(){
        System.out.println("this is over rided update method of mysql");
    }
    @Override
    public void delete(){
        System.out.println("this is over rided delete method of mysql");
    }
}

class oracle implements database{
    @Override
    public void create(){
        System.out.println("this is over rided create method of oracle");
    }
    @Override
    public void read(){
        System.out.println("this is over rided read method of oracle");
    }
    @Override
    public void update(){
        System.out.println("this is over rided update method of oracle");
    }
    @Override
    public void delete(){
        System.out.println("this is over rided delete method of oracle");
    }
}

class mongodb implements database{
    @Override
    public void create(){
        System.out.println("this is over rided create method of mongodb");
    }
    @Override
    public void read(){
        System.out.println("this is over rided read method of mongodb");
    }
    @Override
    public void update(){
        System.out.println("this is over rided update method of mongodb");
    }
    @Override
    public void delete(){
        System.out.println("this is over rided delete method of mongodb");
    }
}

class dataBaseManager{
    public static database getDbObject(String dBname){
        if (dBname.equals("User")) {
            return new mysql();
        }
        else if (dBname.equals("product")) {
            return new oracle();
        }
        else{
            return new mongodb();
        }
    }
}

class abstraction{
    public static void main(String[] args) {
        System.out.println("program starts...");

        database db1 = dataBaseManager.getDbObject("product");
        db1.create();

        System.out.println("program ends...");
    }
}
