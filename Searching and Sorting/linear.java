

import java.util.*;
import java.io.*;

public class linear {
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);



        System.out.println("enter the number of elements in the array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
         
        int i;
        System.out.println("enter the elements in the array");
        for( i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("enter the element ot be searched: ");
        int x = sc.nextInt();

        int index =-1;

        for(i=0;i<n;i++){
            if(arr[i]==x){
                index =i;
                break;
            }
        }

        if(index ==-1){
            System.out.println("element not found");
        }
        else{
            System.out.println("element found at index : "+index);
        }

    }
}
