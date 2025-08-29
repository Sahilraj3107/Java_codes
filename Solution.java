import java.util.*;

class Solution {
  public static int binaryToInteger(String binary) {
    char[] numbers = binary.toCharArray();
    int result = 0;
    for(int i=numbers.length - 1; i>=0; i--)
        if(numbers[i]=='1')
            result += Math.pow(2, (numbers.length-i - 1));
    return result;
}
  public static void main(String[] args){
    int[] arr =new int[3];
    Scanner sc =new Scanner(System.in);
    
    for(int i=0;i<3;i++){
      arr[i]=sc.nextInt();
    }
    sc.close();
     String a =Integer.toBinaryString(arr[0]);
     String b =Integer.toBinaryString(arr[1]);
     String c =Integer.toBinaryString(arr[2]);
     
     String comb1 =a+b+c;
     String comb2 =a+c+b;
     String comb3 =b+a+c;
     String comb4 =b+c+a;
     String comb5 =c+b+a;
     String comb6 =c+a+b;
     int[] comb =new int[6];

    comb[0] =binaryToInteger(comb1);
    comb[1] =binaryToInteger(comb2);
    comb[2] =binaryToInteger(comb3);
    comb[3] =binaryToInteger(comb4);
    comb[4] =binaryToInteger(comb5);
    comb[5] =binaryToInteger(comb6);

    int max =Integer.MIN_VALUE;

    for(int i=0;i<6;i++){
      max =Math.max(max, comb[i]);
    }
    System.out.println(max);

   
    }
  }

