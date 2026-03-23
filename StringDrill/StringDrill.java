package StringDrill;
import java.util.InputMismatchException;
import java.util.Scanner;
public class StringDrill {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str;
        str=sc.nextLine();

        int charCount=str.replaceAll(" ", "").length();
        System.out.println("字符串的字符总数（不包括空格）："+charCount);
        
        String trimmedString=str.trim();
        if(str.isEmpty()){
            System.out.println(0);
        }
        else{
            String[] words=trimmedString.split("\\s+");
            System.out.println("单词数："+words.length);
        }
        
        StringBuilder reversedString=new StringBuilder(str).reverse();
        System.out.println("反转字符串："+reversedString);

        String UpperString=str.toUpperCase();
        System.out.println("大写字符串："+UpperString);
    }
}
