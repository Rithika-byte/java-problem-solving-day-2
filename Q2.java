

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int fp=sc.nextInt();
		int fd=sc.nextInt();
		int fs=sc.nextInt();
		int sp=sc.nextInt();
		int sd=sc.nextInt();
		int ss=sc.nextInt();
		int ap=sc.nextInt();
		int ad=sc.nextInt();
		int as=sc.nextInt();
		
		int price1=(fp*fd/100);
		int p1=fp-price1;
		p1=p1+fs;
		System.out.print(p1);
		
		int price2=(sp*sd/100);
		int p2=sp-price2;
		p2=p2+ss;
		System.out.print(p2);
		
		int price3=(ap*ad/100);
		int p3=ap-price3;
		p3=p3+as;
		System.out.print(p3);
		
		System.out.println("In Flipkart:"+p1);
		System.out.println("In snapdeal:"+p2);
		
		System.out.println("In amazon:"+p3);
		int min=Integer.MAX_VALUE;
		String s ="";
		if(min>p1){
		    min=p1;
		    s="Choose flipkart";
		}
		 if(min>p2){
		    min=p2;
		    s="Choose Snapdeal";
		}
		 if(min>p3){
		    min=p3;
		    s="Choose Amazon";
		}
		
		System.out.println(s);
		if(p1==p2 || p1==p2){
		    System.out.print("flipkart");
		    return;
		}
		if(p2==p3){
		    System.out.print("snapdeal");
		    return;
		}
    }
}
