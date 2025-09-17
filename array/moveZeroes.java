public class moveZeroes {

    static void moverZero(int num[]){
        int n = num.length;
        int i=0,j=1;
        if(n<1){
            return;
        }
        while(j<n){
            if(num[i]==0 && num[j]!=0){
                // swap(num[i],num[j]);
                int t = num[i];
                num[i]=num[j];
                num[j]=t;
                i++;
                j++;
            }
            else if(num[i]==0 && num[j]==0){
                j++;
            }
            else{
                i++;
                j++;
            }
        }

        for(int a :num){
            System.err.print(a+",");
        }

    }


    public static void main(String args[]){
        int arr[] ={0,1,0,3,12};

        moverZero(arr);
    }
}
