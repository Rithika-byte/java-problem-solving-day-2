

import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int balls=sc.nextInt();
		int runs=sc.nextInt();
		int runScored=sc.nextInt();
		int ballsScored=sc.nextInt();
		int over=balls/6;
		System.out.println(over);
		int q=ballsScored/6;
		int r=ballsScored%6;
		double ans=q+(r*0.1);
		System.out.println(ans);
		System.out.println(runScored/ans);
		System.out.println(runs/over);
    }
}
