import java.util.*;
public class reversenumber{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Number to Reverse: ");
        long n=sc.nextInt();
        long X=Math.abs(n);
        boolean sign=true;
        if(n<0){
            sign=false;
        }
        long reverse=0;
        while(X>0){
            reverse=reverse*10+(X%10);
            X=X/10;
            if(reverse<Integer.MIN_VALUE || reverse>Integer.MAX_VALUE){
                System.out.println("0");
            }
        }
        if(!sign){
            System.out.println((int)reverse*-1);
        }
        else{
            System.out.println((int)reverse);
        }
        
    }
}