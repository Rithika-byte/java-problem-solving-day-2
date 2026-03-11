import  java.util.*;

public class String1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.next();
        String s2=sc.next();

        if(s1.length()!=s2.length()){
            System.out.print("False");
            return;
        }
        String s3=s1+s2;
        if(s3.contains(s2)){
            System.out.print("True");
        }
        else{
            System.out.print("False");
        }
    }
}
//s1=hello
//s2=lohel

//output:true;

        // String res="";
        //   int k=s1.length();
        //   for(int i=0;i<k;i++){
        //     res="";
        //     res+=s1.charAt(k-1)+s1.subtring(0);
        //     if(res.equals(s2)){
        //         System.out.print("true");
        //         return;
        //     }
        //   }
        //   System.out.print("False");
//     }
// }


