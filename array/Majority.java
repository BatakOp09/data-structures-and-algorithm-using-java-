public class Majority {

    public static int findMajority(int num[]){
        int count =0;
        Integer majority = null;

        for(int i :num){
            if(count ==0){
                majority = i;
            }
            count+=(i== majority)?1:-1;
        }
        return majority;

    }

    public static void main(String[] args) {
        int arr[] ={2,2,1,1,1,2,2,2};


        System.out.println("the majority element is " +findMajority(arr));
    }
}
