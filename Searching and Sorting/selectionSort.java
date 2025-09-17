import java.util.Arrays;

public class selectionSort {

    public static void sort(int num[]){
        int n = num.length;
        for(int i=0;i<n;i++){
            int min_index = i;
            for(int j=i+1;j<n;j++)
            if(num[j] < num[min_index]){
                min_index = j;
            }
        if(min_index != i){
            //swapping between num[i] and num[min_index]

            int temp = num[i];
            num[i] = num[min_index];
            num[min_index] = temp;
        }
    }

    }
    public static void main(String[] args) {
        int[] n ={20,50,10,45,15,30};

        sort(n);
        System.out.println("sorted elements are: ");
        System.out.println( Arrays.toString(n));
    }
}
