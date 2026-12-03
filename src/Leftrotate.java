import java.util.*;

public class Leftrotate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         /*int n=5;
         int[] arr= {1,2,3,4,5};
         int k=3;
         k=k%n;
         for(int j=0;j<k;j++){
         int temp=arr[0];
         for(int i=1;i<n;i++){
             arr[i-1]=arr[i];
         }
         arr[n-1]=temp;
         }
         for(int i=0;i<n;i++){
             System.out.print(arr[i]+ " ");
         }*/
        int n=5;
        int[] arr= {1,2,3,4,5};
        int k=2;
        k=k%n;
        for(int j=0;j<k;j++){
            int temp=arr[n-1];
            for(int i=n-1;i>0;i--){
                arr[i]=arr[i-1];
            }
            arr[0]=temp;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
