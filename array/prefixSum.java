import java.util.*;

import java.io.*;

public class prefixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the number of rows : ");
        int n = sc.nextInt();

        System.out.println("enter the number of columns : ");
        int m = sc.nextInt();

        int i,j;
        int arr[][]= new int[n][m];

        for( i=0;i<n;i++){
            for( j=0;j<m;j++){
                System.out.println("enter the elements of index "+i+j+" : ");
                arr[i][j]=sc.nextInt();

            }
        }

        System.out.println("enter the row number1 : ");
        int a=sc.nextInt();
        System.out.println("enter the column number1 : ");
        int b= sc.nextInt();

        System.out.println("enter the row number2 : ");
        int c = sc.nextInt();
        System.out.println("enter the column number2 : ");
        int d=sc.nextInt();

        int sum=0;

        for(i=a;i<=c;i++){
            for(j=b;j<=d;j++){
                
                sum+=arr[a][b];
            }
        }

        System.out.println("the sum is : "+sum);
    }
}
