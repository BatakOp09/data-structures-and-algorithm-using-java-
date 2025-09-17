 class solution{
    public static void upper(int n){
         for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void invert(int n){
        for(int i=0;i<n;i++){
            for(int j=n;j>i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


public class pattern10 {
    public static void main(String[] args) {
        int n = 6;
        solution  s = new solution();
        s.upper(n);
        s.invert(n);
    }
}
