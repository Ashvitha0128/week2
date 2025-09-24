import java.util.Scanner;

public class pb4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the  number:");
        int n=sc.nextInt();
         
        int sum=0;
        int dig=0;

        while (n!=0) {
            dig=n%10;
            n=n/10;
            sum+=dig;
        }
        System.out.println(sum);
    }
}
