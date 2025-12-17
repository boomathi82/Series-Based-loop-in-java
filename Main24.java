import java.util.Scanner;
public class Main24{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int N=sc.nextInt();
        System.out.println("Perfect squares between 1 and "+N+" are:");
         for (int i=1;i*i<=N;i++) {
            System.out.print((i*i)+" ");
        }

        sc.close();
    }
}

