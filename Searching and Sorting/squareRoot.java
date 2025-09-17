import java.util.*;
import java.io.*;

public class squareRoot {

         public static int findSquareRoot(int num){
        int low=0, high = num; 
        int result =-1;

        while(low<=high){
            int mid = low+(high-low);
            long val = mid*mid;
            if(val == num){
                //perfect square root
                result = mid;
                break;
            }
            else if(val<num){
                // to store the floor value of the square root if the number is not a perfect square
                result = mid;
                low = mid+1;
            }
            else{
                high= mid-1;
            }
        }
        return result;
    }




    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the squared number for square root");
        int num = sc.nextInt();
        int result ;

        result = findSquareRoot(num);
        if(result!=-1){
            
            System.out.println("the result of the square root of the number is : "+result);
        }
        else{
            System.out.println("error occured");
        }


    }
}
