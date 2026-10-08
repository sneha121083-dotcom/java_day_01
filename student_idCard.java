import java.util.*;
class Student{
    //instance variables
    String name;
    String USN;
    String branch;
    int year;
    //constructor
    Student(String n,String u,String b,int y){
        //this refers current object with which we are working 
        this.name=n;
        this.USN=u;
        this.branch=b;
        this.year=y;
    }
    //displlaying method
    void display_idCard(){
        System.out.println("-------DSU-------");
        System.out.println("Name : "+name);
        System.out.println("Branch : "+branch);
        System.out.println("USN : "+USN);
        System.out.println("year : "+year);
        System.out.println()
    }
}
public class student_idCard{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Student s1=new Student("Harry","101","AI-ML",2);
        s1.display_idCard();
        Student s2=new Student("Sneha","102","AI-ML",2);
        s2.display_idCard();
    }
}