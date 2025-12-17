import java.util.Scanner;
public class Main19{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int N=sc.nextInt();
         int a=0, b=1;
        System.out.println("Fibonacci series up to "+N+" terms:");
        for (int i=1;i<=N;i++) {
            System.out.print(a + " ");
            int next=a+b;
            a=b;
            b=next;
        }
        sc.close();
    }
}

