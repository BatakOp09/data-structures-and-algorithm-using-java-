
import java.util.*;

public class reversal {

    public static void main(String[] args) {
        int arr[]={1,3,5,7,9};
    int n = arr.length;

    for(int i=0;i<n/2;i++){
        //swap the element of the array
        int temp = arr[i];
        arr[i] =arr[n-i-1];
        arr[n-i-1]= temp;
    }

    System.out.println("the reversed array is :");

    for(int i: arr){
        System.out.print(i+" ");
    }

    }

}

// time complexity = O(n)
// space complexity = O(1)