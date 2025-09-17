

public class missing {
    public static void main(String[] args) {
        
        int arr[] ={1,0,3};
        int n = arr.length;
        
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                n=n-1;
            }
        }
        System.out.println(n);

        //sum of n natural numbers
        int sumOfNatural = (((n+1)*(n+2))/2);
        int sum=0;

        //sum of the array
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println();
        System.err.println(sumOfNatural);
        System.out.println(sum);

        int missing = sumOfNatural - sum;

        System.out.println("the missing element is : "+ missing );


    }
}
