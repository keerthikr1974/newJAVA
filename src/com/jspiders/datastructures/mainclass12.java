package com.jspiders.datastructures;
import java.util.ArrayList;
import java.util.Scanner;

//DTO(Data Transfer Object)
class Student {
    private String name;
    private int marks;
    private int rollNo;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
}
public class mainclass12 {
    public static void main(String[] args) {
        System.out.println("Program starts...");

        StudentService sv = new StudentService();
        Student s1 = new Student();

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the student name");
        String name = sc.nextLine();
        s1.setName(name);

        System.out.println("enter the roll no");
        int roll = sc.nextInt();
        s1.setRollNo(roll);

        System.out.println("enter the marks");
        int marks = sc.nextInt();
        s1.setMarks(marks);

        sv.addStudent(s1);
        sv.getStudent(0);
        sv.updateStudentName(0,"karthi");
        sv.deleteStudent(0);
        sv.getStudent(0);

        System.out.println("Program ends...");
    }
}


class StudentService
{
    private ArrayList<Student> a1 = new ArrayList<Student>();

    public void addStudent(Student student){
        a1.add(student);
        System.out.println("Student added");
    }

    public void getStudent(int index){
            System.out.println("Name  : "+a1.get(index).getName());
            System.out.println("Marks : "+a1.get(index).getMarks());
            System.out.println("Roll No :"+a1.get(index).getRollNo());
    }

    public void updateStudentName(int index,String newName){
            a1.get(index).setName(newName);
    }

    public void updateStudentMarks(int index,int newMarks){
        a1.get(index).setMarks(newMarks);
    }

    public void updateStudentRollno(int index,int newRollno){
        a1.get(index).setMarks(newRollno);
    }

    public void deleteStudent(int index){
            a1.remove(index);
        System.out.println("student deleted");
    }
}