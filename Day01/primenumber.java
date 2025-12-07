import java.util.*;
public class primenumber{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number to check whether Prime or Not");
        int n=sc.nextInt();
        int count=2;
        if(n<=1){
            System.out.println("Not a Prime Number");
        }
        while(count*count<n){//to make it more optimal count*count after that same table values exchange and repeat till the value so.
            if(n%count==0){
                System.out.println("Not a Prime Number");
                return;
                
            }
            count++;
        }
        System.out.println("It is a Prime Number");
    }
}