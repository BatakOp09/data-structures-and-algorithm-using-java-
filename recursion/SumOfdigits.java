import java.util.Scanner;

public class SumOfdigits {
    public static int sum(int num){
        
        if(num == 0){
            return 0;
        }
        else{
            return (num%10)+sum(num/10);
        }

    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int num = sc.nextInt();

        int result = sum(num);
        System.out.println("the sum of digit "+num+" is "+result );
        sc.close();
    }
}
