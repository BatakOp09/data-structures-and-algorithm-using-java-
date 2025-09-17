import java.util.Scanner;

public class power {
    public static double func(double a,int b){
        double result=0 , fResult =0;
        int mid ;
        //base case
        if(b==1){
            return a;
        }
        else if(b==0){
            return 0;
        }
        else if(b<0){
            b= -b;
            a=1/a;
            return func(a,b);
        }
        else{
            mid = b/2;
            result = func(a, mid);
            fResult = result*result;
            //even number
            if(b%2==0){
                return fResult;
            }
            //odd number
            else{
                return a*fResult;
            }
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        double num = sc.nextDouble();
        System.out.print("enter the power : ");
        int power = sc.nextInt();

        double result = func(num,power);
        System.out.println("the power "+power+" of the number "+num+" is " + result);
        sc.close();
    }
}
