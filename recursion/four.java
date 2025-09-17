import java.util.Scanner;

public class four {
    public static boolean func(int n){
        if(n==1){
            return true;
        }else if(n%4!=0 || n<=0){
            return false;
        }
        else{
             return func(n/4);
        }
    }

    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number :" );
        int num = sc.nextInt();

        boolean result = func(num);

        if(result == true){
            System.out.println("the number "+ num + " is a power of 4 ");
        }
        else{
            System.out.println("the number "+ num + " is not a power of 4");
        }
    }
}
