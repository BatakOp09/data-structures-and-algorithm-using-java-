import java.util.Scanner;

public class prefixSumOP {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        System.out.println("enter the number of rows : ");
        int n = sc.nextInt();

        System.out.println("enter the number of columns : ");
        int m = sc.nextInt();

        int i,j;
        int arr[][]= new int[n][m];

        for( i=0;i<n;i++){
            for( j=0;j<m;j++){
                arr[i][j]=sc.nextInt();

            }
        }

        System.out.println("enter the row number1 : ");
        int a=sc.nextInt();
        System.out.println("enter the column number1 : ");
        int b= sc.nextInt();

        System.out.println("enter the row number2 : ");
        int c = sc.nextInt();
        System.out.println("enter the column number2 : ");
        int d=sc.nextInt();
        
        //row wise prefix summation
        for(i=0;i<n;i++){
            for(j=1;j<m;j++){
                arr[i][j]+=arr[i][j-1];
            }
        }

        //column-wise prefix summation
        for(i=1;i<n;i++){
            for(j=1;j<m;j++){
                arr[i][j]+=arr[i-1][j];
            }
        }


        int Totalsum=0;
        int upper =0;
        int left =0;
        int repeat =0;

                //prefix summation optimized method formula 
                Totalsum = arr[c][d];
                upper=arr[a-1][d];
                left=arr[c][b-1];
                repeat=arr[a-1][b-1];

            
        int sum = Totalsum-left-upper+repeat;
        System.out.println("total sum : "+Totalsum);
        System.out.println("upper rectangle : "+upper);
        System.out.println("left rectangle : "+left);
        System.out.println("the repeated : "+repeat);
        System.out.println("the reultant sum : "+sum);
    }
}
