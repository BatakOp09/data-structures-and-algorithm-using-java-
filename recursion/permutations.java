import java.util.List;
 import java.util.*;

public class permutations{

    static List<String> lst;

    public static List<String> findPermutation(String s){
        lst = new ArrayList<String>();

        func(s.toCharArray(),0);

        return lst;
    }
    public static void func(char s[] , int fi){
        //base case
        if(fi == s.length-1){
            lst.add(new String(s));
            return ;
        }
        else{
            int i;
            for(i=fi ; i<s.length;i++){
            swap(s,fi,i);
            func(s,fi+1);
            swap(s,fi,i);
            }
        }
    }

    public static void swap(char s[], int a, int b){
        char temp = s[a];
        s[a] = s[b];
        s[b] = temp;
    }


    public static void main(String args[]){
        String s = "ABC";
        List<String> str = findPermutation(s);
        for(String i : str){
            System.out.println(i);
        }
    }
}