import java.util.Scanner;

public class pb7 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.print("enter the  number:");
        int n=sc.nextInt();
        int x=n;
        int dig=0;
        int sum=0;
        while (n>0) {
            dig=n%10;
            n=n/10;
            sum=dig+n;
        }

        if(x%sum==0){
            System.out.println("Harshad number");
        }
        else{
            System.out.println("not harshad number");
        }
}
}

