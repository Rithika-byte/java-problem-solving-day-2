
import java.util.Scanner;

public class Treasure {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
         n=Math.abs(n); 
        int a=n/1000;
        int b=n%10;
        System.out.print(a+b);
    }
}

