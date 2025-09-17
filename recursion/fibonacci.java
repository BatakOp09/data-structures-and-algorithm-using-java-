import java.util.Scanner;

public class fibonacci {

    public static int findFibonacci(int n){
        if(n==1 || n==0){
            return n;
        }
        else{
            return findFibonacci(n-1)+findFibonacci(n-2);
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number :");
        int n = sc.nextInt();

        int result = findFibonacci(n);
        System.out.println("the result is :"+result);
        sc.close();
    }
}
