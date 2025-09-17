import java.util.Scanner;

public class factorial {

    public static int factorialNum(int n){
        int result =0;
        if(n==0 || n==1){
            return 1;
        }
        else{
        result= n*factorialNum(n-1);
        }
        return result;
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        
        System.out.print("enter the factorial number : ");
        int num = sc.nextInt();

        int result = factorialNum(num);
    System.out.println("the factorial of "+ num + " is "+ result);
    sc.close();
    }
}
