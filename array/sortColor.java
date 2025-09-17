public class sortColor {

    static void sort(int arr[]){
        int n = arr.length;
        int p0=0;
        int p2 = n-1;
        int curr =0;

        while(curr<=p2){
            if(arr[curr]==0 ){
                int temp = arr[curr];
                arr[curr] = arr[p0];
                arr[p0]=temp;
                curr++;
                p0++;
            }
            else if(arr[curr] ==2){
                int temp = arr[curr];
                arr[curr] = arr[p2];
                arr[p2] = temp;
                p2--;
            }
            else{
                curr++;
            }
        }

            for(int i :arr){
                System.out.print(i+",");
            }
    }
    public static void main(String args[]){
        int num[] ={2,0,2,1,1,0};
        sort(num);
    }
}
