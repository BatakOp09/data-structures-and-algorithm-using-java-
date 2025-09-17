

import java.util.*;

public class pallindrone{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("enter your array size");
         n= sc.nextInt();
        int arr[] = new int[n];
        int flag=0; //flag variable
        
        for(int i=0;i<n;i++){
             System.out.print("enter the numbers of "+ i +" index: ");
              arr[i]= sc.nextInt();
        }

        for(int i=0;i<n/2;i++){ // array length is divided by 2
            if(arr[i] != arr[n-1-i]){
                flag=1;
                System.out.println("the array is not a pallindrone");
                break;
            }
        }

        if(flag==0){
            System.out.println("the array is pallidromic array");
        }
    }
}


//time complexity =O(n)
//space complexity= O(1)