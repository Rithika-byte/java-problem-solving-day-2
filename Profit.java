import java.util.Scanner;

public class Profit {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         int copy=sc.nextInt();
         int cost=sc.nextInt();
         int exp=sc.nextInt();

         //(a*b)-((a*c)+100) --> to calculate the profit

         System.out.print((cost*copy)-((copy*exp)+100));
     }
}
