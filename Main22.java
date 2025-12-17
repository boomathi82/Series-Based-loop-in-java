import java.util.Scanner;
public class Main22{
    static int sumOfDigits(int n){
        int sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
    static boolean isMagic(int n){
        while (n>9){
            n=sumOfDigits(n);
        }
        return n==1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int N=sc.nextInt();
        System.out.println("Magic numbers between 1 and " + N + " are:");
        for (int i=1;i<=N;i++){
            if (isMagic(i)) {
                System.out.print(i +" ");
            }
        }
        sc.close();
    }
}
