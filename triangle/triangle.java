package triangle;
import java.util.InputMismatchException;
import java.util.Scanner;
public class triangle {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n;
        while(true){
            try{
                n=sc.nextInt();
                if(1<=n&&n<=10){
                    break;
                }
                else{
                    System.out.println("请输入1-10之内的整数n");
                }
            }catch(InputMismatchException e){
                System.out.println("请输入1-10之内的整数n");
                sc.next();
            }
        }
        int[][] triangle=new int[n][];
        for(int i=0;i<n;i++){
            triangle[i]=new int[i+1];//第i行有i+1个元素
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                if(j==0||j==i){
                    triangle[i][j]=1;
                }
                else{
                    triangle[i][j]=triangle[i-1][j-1]+triangle[i-1][j];
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(triangle[i][j]+" ");
            }
            System.out.printf("\n");
        }
    }
}
