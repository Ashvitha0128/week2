import java.util.Scanner;

public class pb10 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("enter the  number:");
        int n=sc.nextInt();
        int x=n;
        int dig=0;
        int rev=0;
        while(n>0){
            dig=n%10;
            rev=rev*10+dig;
            n=n/10;    
        }
        System.out.println(rev);

}
}
