
import java.util.ArrayList;

public class sumOfsubsets{
    public static ArrayList<Integer> sum(ArrayList<Integer> ar , int n){
        ArrayList<Integer> ans = new ArrayList<Integer>();
        int idx =0;
        int sum =0;
        func(ar, ans, idx, sum, n);
        return ans;



    }

    public static void func(ArrayList<Integer> arr, ArrayList<Integer> ans, int idx , int sum , int n){
        if(idx == n){
            ans.add(sum);
            return;
        }
        else{
            func(arr, ans, idx+1, sum+arr.get(idx), n); // when we include the elements in the subset
            func(arr, ans, idx+1, sum, n);// when we don't include the elements in the subset
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        a.add(2);
        a.add(3);

        System.out.println("the output : " +sum(a, 2));


    }
}