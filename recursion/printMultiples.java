import java.util.Scanner;

public class printMultiples {

    public static void printMulti(int n,int k){
        if(k==1){
            System.out.println(n);
        }
        else{
            printMulti(n, k-1);
            System.out.println(n*k);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number whose multiple you want : ");
        int n= sc.nextInt();
        System.out.print("enter the multiple limit of the number :");
        int k = sc.nextInt();

        sc.close();
    }
}
