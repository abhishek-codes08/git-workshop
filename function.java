import java.util.Scanner;

public class function {
    public static void check(int n){
        int count=0;
        if(n<=1){
            System.out.println("not prime");
            return;
        }
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("prime number");
        }
        else{
            System.out.println("not prime number");
        }

    }
    public static void main(String[]args){
        Scanner Sc=new Scanner(System.in);
        System.out.print("enter a number: ");
        int n=Sc.nextInt();
        check(n);
        }
}
