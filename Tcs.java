
import java.util.Scanner;

public class Tcs {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int amount = sc.nextInt();
        int a = amount/2000;
        amount=amount%2000;
        
        int b=amount/500;
        amount=amount%500;

        int c=amount/200;
        amount=amount%200;

        int d=amount/100;

        System.out.println("Number of 2000 Rs is : "+a);
        System.out.println("Number of 500 Rs is : "+b);
        System.out.println("Number of 200 Rs is : "+c);
        System.out.println("Number of 100 Rs is : "+d);


    }
}

//TCS QUESTION