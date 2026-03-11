

import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double c=sc.nextDouble();
        findRoots(a,b,c);
    }

    public static void findRoots(double a,double b, double c){
        double d=((b*b)-(4*a*c));
        if(d>0){
            double root1= ((-b+Math.sqrt(d))/(2*a));
            double root2= ((-b+Math.sqrt(d))/(2*a));
            System.out.println(root1);
            System.out.println(root2);

        }
        else if (d==0){
            double root= (-b/(2*a));
            System.out.print(root);
        }
        else{
            System.out.println("Imaginaery roots");
        }
    }
    
}