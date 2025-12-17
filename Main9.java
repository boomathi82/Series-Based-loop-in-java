import java.util.Scanner;
class Main9{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
         System.out.print("Enter how many numbers you want to sum: ");
        int N=sc.nextInt();
         int sum=0;
          System.out.println("Enter "+ N +" numbers:");
        for (int i=0;i<N;i++) {
            int num=sc.nextInt();
            sum+=num;
        }
         System.out.println("The sum of the given numbers is: "+sum);
    }
}
