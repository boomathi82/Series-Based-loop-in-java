import java.util.Scanner;
public class Main21{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N: ");
        int N=sc.nextInt();
        System.out.println("Buzz numbers between 1 and " + N + " are:");
        for (int i=1;i<=N;i++){
            if (i%7==0 || i%10 ==7){
                System.out.print(i +" ");
            }
        }
         sc.close();
    }
}
