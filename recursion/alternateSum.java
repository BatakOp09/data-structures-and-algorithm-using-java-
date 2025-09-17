import java.util.Scanner;

public class alternateSum {
    public static int sum(int n){
        if(n == 0){
            return 0;
        }

        else if(n%2==0){
            return sum(n-1)-n;

        }
        else{
            return sum(n-1)+n;
        }
    }


    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the number  : " );
        int num = sc.nextInt();

        int result = sum(num);
        System.out.print("the alternate sum of the number "+num+" is "+result);
        sc.close();
    }
}
