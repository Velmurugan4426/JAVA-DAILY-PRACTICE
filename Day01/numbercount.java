import java.util.*;
public class numbercount{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Number to count: ");
        int n=sc.nextInt();
        int count=(int)Math.log10(n)+1;//default maths value double so here we doing the type casting.
        System.out.println(count);
    }
}