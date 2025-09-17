import java.util.Scanner;

public class gcd {
    public static int gcd(int a, int b){
        if(a==0){
            return b;
        }
        else if(b==0){
            return a;
        }
        else if(a>b){
            return gcd(b,a%b);
        }
        else{
            return gcd(a,b%a);
        }
    }
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter the first number : ");
    int a = sc.nextInt();
    System.out.print("enter the second number : ");
    int b = sc.nextInt();

    int ans = gcd(a,b);
    System.out.print("the answer is : "+ ans);
   } 
}
