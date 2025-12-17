import java.util.Scanner;
public class Main15{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int N=sc.nextInt();
         int count=0; 
        int num=2;   
         System.out.println("First "+N+" prime numbers are:");
         while (count<N){
            if (isPrime(num)) {
                System.out.print(num +" ");
                count++;
            }
            num++;
        }
    }
    static boolean isPrime(int num){
        if (num<=1) return false;
        for (int i=2;i<=Math.sqrt(num);i++){
            if (num%i==0) return false;
        }
        return true;
    }
}
