import java.util.Scanner;

public class binary {
    //function definition
        static int binarySearch(int ar[],int x){
            int high = ar.length-1;
            int low= 0;
            int mid;

            while(low<=high){
                //to avoid overlow
                mid = low+(high-low)/2;
                if(ar[mid]==x){
                    return mid;
                }
                else if(ar[mid] < x){
                    low= mid+1;
                }
                else if(ar[mid] >x){
                    high = mid-1;
                }
            }
            return 0;
        }

    public static void main(String[] args) {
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
            //function calling
        int a =binarySearch(arr,x);
        if(a!=0){
            System.out.println("the element is found at index : "+a);
        }
        else{
            System.out.println("element not found ");
        }
        


    }
}
