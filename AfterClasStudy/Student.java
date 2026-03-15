package AfterClasStudy;
import java.util.Scanner;
public class Student{
    static int totalnum=0;
    private String name;
    private int age;
    public Student(String name){
        //构造函数
        this.name=name;
        totalnum++;
    }
    public Student(){
        totalnum++;
    }
    public static void showTotalnum(){
        System.out.println("The amount of students = "+totalnum);
    }
    public void showName(){
        System.out.println(name);
    }
    public void showAge(){
        System.out.println(age);
    }
    public static void main(String args[]){
        Student.showTotalnum();
        Student s1=new Student("Rei");
        Student s2=new Student("Lucia");
        Student s3=new Student();
        System.out.println("students are below:");
        s1.showName();
        s2.showName();
        System.out.println("Please input the third student's name:");
        Scanner sc=new Scanner(System.in);
        s3.name=sc.next();
        s3.showName();
        Student.showTotalnum();
        int[] arr={0,1,2,3,4,5};
        for(int i:arr){
            System.out.println(i+" ");
        }
        System.out.println("test the System.err");
        System.err.println("!this is an err!");
        //test
    }
}