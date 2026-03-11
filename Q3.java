
import java.util.Scanner;



public class Q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextByte();
        int k=sc.nextInt();
        int count=0;
        for(int i=0;i<r;i++){
            count++;
        }
        for(int i=1;i<c;i++){
            count++;
        }
        for(int i=1;i<r;i++){
            count++;
        }

        if(count>=k){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }
}
