import java.util.*;

public class sep21 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        String name=sc.nextLine();
//        boolean[] visited=new boolean[name.length()];
//        for(int i=0;i<name.length();i++){
//            char ch=name.charAt(i);
//            if(visited[i]){
//                continue;
//            }
//            for(int j=0;j<name.length();j++){
//                if(ch==name.charAt(j)){
//                    visited[j]=true;
//                }
//            }
//
//            System.out.print(name.charAt(i));
//        }
//        String name=sc.nextLine();
//        for(int i=0;i<name.length();i++){
//            char ch=name.charAt(i);
//            int count=0;
//            for(int j=0;j<name.length();j++){
//                if(ch==name.charAt(j)){
//                    count++;
//                }
//            }
//            if(count==1){
//                System.out.println(ch);
//                break;
//            }
//        }

//        int n=sc.nextInt();
//        int[] arr=new int[n-1];
//        for(int i=0;i<n-1;i++){
//            arr[i]=sc.nextInt();
//        }
//        int expected_total=n*(n+1)/2;
//        int original_total=0;
//        for(int i=0;i<n-1;i++){
//            original_total+=arr[i];
//        }
//        int missing=expected_total-original_total;
//        System.out.println(missing);

//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        boolean[] visited=new boolean[n];
//        for(int i=0;i<n;i++){
//            if(visited[i]){
//                continue;
//            }
//            int count=0;
//            for(int j=0;j<n;j++){
//                if(arr[i]==arr[j]){
//                    count++;
//                    visited[j]=true;
//                }
//            }
//            System.out.println(arr[i]+" "+count);
//        }

//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        int max=arr[0];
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
//        String name=sc.nextLine();
//        String[] sentence=name.split(" ");
//        for(int i=sentence.length-1;i>=0;i--){
//            System.out.print(sentence[i]+" ");
//        }
        String name=sc.nextLine();
        String[] word=name.split(" ");

//        int count=0;
//        for(int i= 0;i<word.length;i++){
//            count++;
//        }
//        System.out.println(count);//unnecesary
        System.out.println(word.length);
    }
}
