import java.util.*;;
public class pb12 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("enter the  number:");
        int n=sc.nextInt();
        int x=n;
        int dig=0;
        int sum=0;
        while(n>0 && sum>0){
            dig=n%10;
            n=n/10;  
            sum+=dig;      
        }
        // int s=sum;
        // while(s>0){
        //     dig=s%10;
        //     s=s/10;  
        //     sum+=dig;   
        // }

        if(sum==1){
            System.out.println("magic number");
        }
        else{
            System.out.println("not magic number");
        }
     sc.close();   
    }
}
