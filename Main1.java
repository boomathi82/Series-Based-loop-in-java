import java.util.Scanner;
public class Main1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int N = sc.nextInt();
        for (int i = 0; i <= N; i++) {
            System.out.print(i + " ");
        }
    }
}
