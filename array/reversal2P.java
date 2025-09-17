public class reversal2P {
    public static void rotatek(int num[],int k){
        int n = num.length;

        k=k%n; // so that k does not go array out of bounds

        reverse(num,0,n-k-1);
        reverse(num,n-k,n-1);
        reverse(num,0,n-1);


        for(int i = 0;i<n;i++){
            System.out.print(num[i]+",");
        }
    }

    public static void reverse(int num[] , int start, int end){
        while(start<end){
            int temp = num[start];
            num[start] = num[end];
            num[end] = temp;
            start++;
            end--;
        }
    }
    
    public static void main(String[] args) {
        int n[] ={1,2,3,4,5,6,7};
        int k = 3;

        rotatek(n,k);
    }
}
