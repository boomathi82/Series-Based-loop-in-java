import java.util.Scanner;
class Main8{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
         System.out.print("Enter N: ");
        int N=sc.nextInt();
        int sumEven=0;
        int sumOdd=0;
        for (int i=1;i<=N;i++) {
            if (i%2==0) {
                sumEven+=i;
            }else{
                sumOdd+=i;
            }
        }
         System.out.println("Sum of even numbers till " +N+" is: "+sumEven);
        System.out.println("Sum of odd numbers till " +N+" is: "+sumOdd);
    }
}
