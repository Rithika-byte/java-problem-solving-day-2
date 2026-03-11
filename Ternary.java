
import java.util.Scanner;

public class Ternary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        // boolean n=(a>b)?true:false;
        // if(true){
        //     int n1=(a>c)?a:c;
        //     System.out.print(n1);
        // }
        // else{
        //     int n2=(b>c)?b:c;
        //     System.out.print(n2);

        // }

        int n=(a>b)?a:b;
        int m=(n>c)?n:c;
        System.out.print(m);

        // int larger = (a>b)?((a>c)?a:c):((b>c)?b:c);            <=== CAN USE THIS METHOD ALSO!!
        // System.out.print(larger);

        
    }
}
