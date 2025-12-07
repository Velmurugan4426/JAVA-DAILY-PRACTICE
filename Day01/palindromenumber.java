import java.util.*;
public class palindromenumber{
    @SuppressWarnings("UnnecessaryReturnStatement")
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number to check plaindrome or not: ");
        int k=sc.nextInt();
        int n=k;
        int reverse=0;
        while(n>0){
            reverse=reverse*10+(n%10);
            n=n/10;
        }
        if(k==reverse){
             System.out.println("Yes it is a palindrome");
        }
        else{
            System.out.println("Not a Palindrome");
        }

    }
}