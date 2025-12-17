import java.util.Scanner;
public class Main23{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int N=sc.nextInt();
        System.out.println("Numbers between 1 and "+N+" that are powers of 2:");
         int num=1;
        while(num<=N){
            System.out.print(num +" ");
            num*=2; 
        }
        sc.close();
    }
}

