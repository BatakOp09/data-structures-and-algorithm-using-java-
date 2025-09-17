import java.util.Scanner;
import java.io.*;

public class stairs {

    public static int count(int n){
        int result =0;
        if(n<=1){
            return n;
        }
        else{
            result = count(n-1)+count(n-2);
            return result;
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
            System.out.print("enter the number of stairs : ");
            int num = sc.nextInt();

            int result = count(num+1);
            System.out.print("the number of ways are : "+result);
            sc.close();

    }
}
