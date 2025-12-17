import java.util.Scanner;
public class Main5{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n,sum=0;
        System.out.print("Enter N: ");
        n = sc.nextInt();
        for (int i=1;i<=n;i++) {
            sum=sum+i;
        }
         System.out.println("Sum of first " + n + " natural numbers = " + sum);
    }
}
