import java.util.Scanner;

public class binarySearch {
    //recursive function
    public static int search(int[] arr,int low, int high, int x){
        int result =-1;// no elements found
        while(low<= high){
            int mid = low+(high-low)/2;
            if(arr[mid] == x){
                return mid;
            }
            else if(arr[mid]<x){
                //right search
                return search(arr,mid+1,high,x);
            }
            else{
                //left search
                return search(arr, low, mid-1, x);
            }
        }
        return result;
    }

    //driver code
    public static void main(String[] args) {
        int[] arr ={2,4,6,8,11,12,23,34};
        int high = arr.length-1;
        int low =0;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number to be searched");
        int x= sc.nextInt();
        //function call
        int result = search(arr,low,high,x);
        System.out.println("the element is at the "+result+ " index of the array");
        sc.close();
    }
}
