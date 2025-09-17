import java.util.Arrays;

public class insertionSort {

    public static void sort(int[] ar){
        int n = ar.length;
        for(int i=0;i<n;i++){
            int j=i;
            while(j>0 && ar[j]<ar[j-1]){
                //swapping the data

                int temp = ar[j];
                ar[j] = ar[j-1];
                ar[j-1] = temp;

                j--;

            }
        }
    }
    public static void main(String[] args) {
        int[] num = {20,10,1,4,38,29,78,0};

        sort(num);
        System.out.println("the sorted array is : ");
        System.out.println(Arrays.toString(num));
    }
}
