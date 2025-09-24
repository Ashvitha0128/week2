import java.util.Scanner;

public class pb8 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("enter the  number:");
        int n=sc.nextInt();
        int x=n;
        int dig=0;
        int sum=0;
        int prd=1; 
        while (n>0) {
            dig=n%10;
            n=n/10;
            sum+=dig;
            prd*=dig;  
        }

        if(sum==prd){
            System.out.println("spy number");
        }
        else{
            System.out.println("not spy number");
        }
}
}
