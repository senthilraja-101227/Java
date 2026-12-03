import java.util.*;
public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        for(int i=0;i<n;i++){
//            System.out.println(arr[i]);
//        }
        //Palindrome
//        int n1 = sc.nextInt();
//        int original=n1;
//        int rev=0;
//        while (n1>0){
//            int rem=n1%10;
//            rev=rev*10+rem;
//            n1/=10;
//        }
//        if(rev==original) {
//            System.out.println("Palindrome");
//        }
//        else{
//            System.out.println("Not Palindrome");
//        }

//        int n=sc.nextInt();
//        boolean isPrime=true;
//        for(int i=2;i<n;i++){
//            if(n%i==0){
//                isPrime=false;
//            }
//        }
//        if(isPrime){
//            System.out.println("Prime");
//        }
//        else {
//            System.out.println("Not Prime");
//        }
//        int n = sc.nextInt();
//        int f0 = 0;
//        int f1 = 1;
//        System.out.print(f0+" "+f1+" ");
//
//        for (int i = 2; i < n; i++) {
//            int next = f0 + f1;
//            f0 = f1;
//            f1 = next;
//            System.out.print(next+" ");
//        }

//int n=sc.nextInt();
//int[] arr=new int[n];
//for(int i=0;i<n;i++){
//    arr[i]=sc.nextInt();
//}
//int mini=arr[0];
//int sum=arr[0];
//for(int i=1;i<n;i++){
  // if(arr[i]<mini){
    //   mini=arr[i];
//    sum+=arr[i];
//
//}
//        System.out.println(sum);
//        int n=sc.nextInt();
//        int[] arr=new int[n];;
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        int max=arr[0];
//        //int secmax=arr[0];
//        int secmax=Integer.MIN_VALUE;
//        for(int i=1;i<n;i++){
//            if(arr[i]>max){
//                secmax=max;
//                max=arr[i];
//            }
//            else if(arr[i]!=max && arr[i]>secmax){
//                secmax=arr[i];
//            }
//        }
//        System.out.println(secmax);
//        int num=sc.nextInt();
//        int sum=0;
//        int count=0;
//        while(num>0){
//            int rem=num%10;
//            sum+=rem;
//            num/=10;
//            count++;
//        }
//        System.out.println(sum+" "+count);
//        int num=sc.nextInt();
//        int original=num;
//        int sum=0;
//        int cube=0;
//        while(num>0){
//            int rem=num%10;
//            cube=rem*rem*rem;
//            sum+=cube;
//            num/=10;
//        }
//        if(original==sum){
//            System.out.println("Armstrong");
//        }
//        else{
//            System.out.println("Not Armstrong");
//        }

        int freq=sc.nextInt();
        boolean visited=false;
        int[] arr=new int[freq];
        for(int i=0;i<freq;i++){
            arr[i]=sc.nextInt();
        }
        int count=0;
        for(int i=0;i<freq;i++){
            for(int j=i+1;j<freq;j++){
                if(arr[i]==arr[j]){
                    visited=true;
                    count++;
                    continue;
                }
            }
        }


    }
}