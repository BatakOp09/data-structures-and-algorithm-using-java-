import java.util.Arrays;

public class bubbleSort {

    public static void bubble(int ar[]){
        int n = ar.length;
        boolean swapped = false;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if(ar[j]>ar[j+1]){
                    int temp = ar[j];
                    ar[j] = ar[j+1];
                    ar[j+1]=temp;

                    swapped = true;
                }
                if(!swapped){ // swapped == false
                    break;
                }
            }
        }
    }

    
     public static void main(String[] args) {
        int n[] ={20,13,10,50,45,90,2};

        bubble(n);

        System.out.println("the sorted array is :");
        System.out.println(Arrays.toString(n));
     }
}