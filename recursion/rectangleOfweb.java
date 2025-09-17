import java.util.Scanner;

public class rectangle{

    public static int[] rect(int area){
        int root = (int) Math.sqrt(area);
        if(Math.pow(root,2) == area){
            return new int[] {root,root};
        }
        else{
            int[] ans = new int[2];
            return func(ans,area,root);
        }
    }
    private static int[] func(int[] ans, int  area , int root){
        if(area % root ==0){
            ans[0] = area/root;
            ans[1] = root;
            return ans;
        }
        else{
            return func(ans,area,root-1);
        }
    }
}



public class rectangleOfweb{
    public static void main(String args[]){
        rectangle r = new rectangle();
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the area of the webpage : ");
        int area = sc.nextInt();
        int [] answer  = new int[2];
        answer = r.rect(area);
        System.out.println("the length of the webpage is "+answer[0]);
        System.out.println("the width of the webpage is "+ answer[1]);

    }
}