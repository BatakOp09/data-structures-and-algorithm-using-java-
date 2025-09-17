import java.util.*;


public class matrixRotation {

    public static void Rotate(int arr[][]){
        int m=arr.length; //rows
        int n=arr[0].length; //columns

        //transpose of a matrix
        for(int i=0;i<m;i++){
            for(int j=i;j<n;j++){
                int temp = arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }

            //swap the left side with the right side
            for(int i=0;i<m;i++){
                int leftIndex=0;
                int rightIndex=n-1;

                while(leftIndex<rightIndex){
                    int temp =arr[i][leftIndex];
                     arr[i][leftIndex] = arr[i][rightIndex];
                    arr[i][rightIndex]= temp;
                    leftIndex++;
                    rightIndex--;
                }
            }
        }


    public static void main(String[] args) {
        int a[][]={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };

        

        Rotate(a);

        // for(int i[]:a){
        //     for(int j:i){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

        for(var mat: a){
            System.out.println(Arrays.toString(mat));
        }


    }
}
