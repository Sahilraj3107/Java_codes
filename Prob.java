import java.util.*;

public class Prob {

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int t =sc.nextInt();

         sc.close();
       while(t-->0){
        int n=sc.nextInt();

       String a =sc.next();
       String b =sc.next();

       int zero=0;
      int fz=0;
       for(int i=(n-1);i>=0;i--){
        if(a.charAt(i)=='0'){
            fz=i;
            break;
        }
       }
       
       String x =a.substring(0,fz+1) +b.substring(fz);

       for(int i=0;i<=fz;i++){
        if(a.charAt(i)=='0')zero++;
       }
System.out.println(x);
System.out.println(zero);
      
       
       }
       
    }
}