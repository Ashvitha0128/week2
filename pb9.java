import java.util.Scanner;

public class pb9 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("enter the  number:");
        int n=sc.nextInt();
        int x=n;
        int dig=0;
        int sum=0;
        int y=n*n;
        while (y>0) {
            dig=y%10;
            y=y/10;
            sum+=dig;
        }

        if(sum==x){
            System.out.println("neon number");
        }
        else{
            System.out.println("non neon number");
        }


}
}
