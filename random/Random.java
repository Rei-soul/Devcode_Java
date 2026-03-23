package random;

public class Random {
    public static void main(String args[]){
        int count=0;
        int num1,num2;
        do{
            num1=(int)(Math.random()*6+1);
            num2=(int)(Math.random()*6+1);
            count++;
            System.out.printf("第%d次:骰子1=%d,骰子2=%d,总点数=%d\n",count,num1,num2,num1+num2);
        }while(!(num1==1&&num2==1));
        System.out.println("*********************");
        System.out.println("总共投掷了"+count+"次");
    }
}
