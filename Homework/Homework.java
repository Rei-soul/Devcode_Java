package Homework;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Homework {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int N;
        int sum=0;
        while(true){
            try{
                N=sc.nextInt();
                if(N>0){
                    break;
                }
                else{
                    System.out.println("Error! 输入个数应该为大于0的正整数");
                }
            }
            catch(InputMismatchException e){
                System.out.println("Error! 输入应该是整数,请重新输入");
                sc.next();
            }
        }
        int cnt=0;
        while(cnt<N){
            try{
                sum+=sc.nextInt();
                cnt++;
            }catch(InputMismatchException e){
                System.out.println("Error! 输入应该是整数,请重新输入");
                sc.next();
            }
        }
        double result=(double)sum/(double)N;
        System.out.println(result);
    }
}
