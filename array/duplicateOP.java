import java.util.*;

public class duplicateOP {
        public  static List<Integer> duplicate(int[] num){
            List<Integer> res= new ArrayList<Integer>();

            for(int i =0;i<num.length;i++){
                int index = Math.abs(num[i])-1;
                if(num[index]<0){
                        res.add(Math.abs(num[i]));
                }
                num[index] = -num[index];
            }
            return res;
        }


    public static void main(String[] args) {
        int n[] ={4,3,2,5,7,8,10,3,2,3,4,2};

        List<Integer> arr = duplicate(n);
        System.out.println(arr);
    }
}
