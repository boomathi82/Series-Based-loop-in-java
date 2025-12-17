import java.util.Scanner;
class Main18{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int N = sc.nextInt();
        System.out.println("Perfect numbers between 1 and " + N + " are:");
         for (int i = 1; i <= N; i++) {
            if (isPerfect(i)) {
                System.out.println(i);
            }
        }
        sc.close();
    }
    static boolean isPerfect(int num) {
        int sum = 0;
        for (int i = 1; i <= num / 2; i++) {  
            if (num % i == 0) {
                sum += i;
            }
        }
        return sum == num;
    }
}
