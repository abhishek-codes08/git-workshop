import java.util.Scanner;
public class main{
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.print("enter n=");
        int n=Sc.nextInt();
        //System.out.print("enter m=");
        //int m=Sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
             System.out.print(j+" ");   
            }
            System.out.println();
        }
        //System.out.println("hello")
    }
}