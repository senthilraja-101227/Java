import java.util.*;

public class sep25 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt();
//        int sum=0;
//        for(int i=1;i<n;i++){
//          if(n%i==0){
//              sum+=i;
//          }
//        }
//     if(n==sum){
//         System.out.println("Perfect");
//     }
//     else {
//         System.out.println("Not Perfect");
//     }

        //strong
//        int n1=sc.nextInt();
//        int sum=0;
//        int original=n1;
//        while(n1>0){
//            int rem=n1%10;
//            int fact=1;
//            for(int i=1;i<=rem;i++) {
//                fact *= i;
//            }
//            sum += fact;
//            n1/=10;
//        }
//        if(original==sum){
//            System.out.println("Strong number");
//        }
//        else {
//            System.out.println("Not strong");
//        }

        //armstrong
//        int n2=sc.nextInt();
//        int temp=n2;
//        int count=0;
//        while (temp>0){
//            temp/=10;
//            count++;
//        }
//        temp=n2;
//        int sum=0;
//        while(temp>0){
//            int rem=temp%10;
//            sum+=(int)Math.pow(rem,count);
//            temp/=10;
//        }
//        if(n2==sum){
//            System.out.println("Armstrong");
//        }
//        else {
//            System.out.println("Not Armstrong");
//        }



//        int n3=sc.nextInt();
//        int[] arr=new int[n3];
//        for(int i=0;i<n3;i++){
//            arr[i]=sc.nextInt();
//        }
//        int maxi=arr[0];
//        int mini=arr[0];
//        for(int i=0;i<n3;i++){
//            if(arr[i]>maxi){
//                maxi=arr[i];
//            }
//            if(arr[i]<mini){
//                mini=arr[i];
//            }
//        }
//        System.out.println(maxi + " "+mini);

//        int n4=sc.nextInt();
//        int[] arr=new int[n4];
//        for(int i=0;i<n4;i++){
//            arr[i]=sc.nextInt();
//        }
//        int sum=0,odd=0,even=0;
//        for(int i=0;i<n4;i++){
//            sum+=arr[i];
//            if(arr[i]%2==0){
//                even++;
//            }
//            else{
//                odd++;
//            }
//        }
//        System.out.println(" oddcount "+odd+" evencount "+even + " Sum "+sum);


//        int n5=sc.nextInt();
//        boolean isFound=false;
//        int[] arr=new int[n5];
//        for(int i=0;i<n5;i++){
//            arr[i]=sc.nextInt();
//        }
//        int key=sc.nextInt();
//        for(int i=0;i<n5;i++){
//            if(arr[i]==key){
//                isFound=true;
//            }
//        }
//        if(isFound){
//            System.out.println("Found");
//        }
//        else{
//            System.out.println("Not Found");
//        }


//        int n6=sc.nextInt();
//        int[] arr=new int[n6];
//        for(int i=0;i<n6;i++){
//            arr[i]=sc.nextInt();
//        }
//        for(int i=n6-1;i>=0;i--){
//            System.out.print(arr[i] + " ");
//        }

//        int n7=sc.nextInt();
//        int[] arr=new int[n7];
//        for(int i=0;i<n7;i++){
//            arr[i]=sc.nextInt();
//        }
//        int max=arr[0];
//        int secmax=Integer.MIN_VALUE;
//        for(int i=0;i<n7;i++){
//            if(arr[i]>max){
//                secmax=max;
//                max=arr[i];
//            }
//            else if(arr[i]>secmax && arr[i]!=max){
//                secmax=arr[i];
//            }
//        }
//        System.out.println(secmax);

//        int n8=sc.nextInt();
//        int[] arr=new int[n8];
//        for(int i=0;i<n8;i++){
//            arr[i]=sc.nextInt();
//        }
//        int min=arr[0];
//        int secmin=Integer.MAX_VALUE;
//        for(int i=0;i<n8;i++){
//            if(arr[i]<min){
//                secmin=min;
//                min=arr[i];
//            }
//            else if(arr[i]<secmin && arr[i]!=min){
//                secmin=arr[i];
//            }
//        }
//        System.out.println(secmin);

        //missing number
//        int n=sc.nextInt();
//        int[] arr=new int[n-1];
//        for(int i=0;i<n-1;i++){
//            arr[i]=sc.nextInt();
//        }
//        int total=n*(n+1)/2;
//        int sum=0;
//        for(int i=0;i<n-1;i++){
//           sum+=arr[i];
//        }
//        int missing=total-sum;
//        System.out.println(missing);

        //move all zeros to end
//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        boolean[] zeros=new boolean[n];
//        int[] newarr=new int[n];
//        int j=0;
//        for(int i=0;i<n;i++){
//            if(arr[i]!=0){
//                newarr[j]=arr[i];
//                j++;
//            }
//        }
//        for(int i=0;i<n;i++){
//            System.out.print(newarr[i]+" ");
//        }

        //frequency
//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        boolean[] visited=new boolean[n];
//        for(int i=0;i<n;i++){
//           if(visited[i]){
//               continue;
//           }
//            int count=0;
//            for(int j=0;j<n;j++){
//                if(arr[i]==arr[j]){
//                    count++;
//                    visited[j]=true;
//                }
//            }
//            System.out.println(arr[i] + " "+count);
//        }


    }
}
