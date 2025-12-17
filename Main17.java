import java.util.Scanner;

class Main17{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int N = sc.nextInt();
        System.out.println("Strong numbers between 1 and " + N + " are:");
         for (int i = 1; i <= N; i++) {
            if (isStrong(i)) {
                System.out.println(i);
            }
        }
         sc.close();
    }
    static boolean isStrong(int num) {
        int sum = 0, temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        return sum == num;
    }
    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}
