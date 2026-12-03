import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //int n = sc.nextInt();
//        int fact = 1;
//        for (int i = 1; i <=n; i++) {
//            fact *= i;
//        }
//        System.out.println(fact);
//        int sum=0;
//        for(int i=1;i<=n;i++){
//            sum+=i;
//        }
//        System.out.println(sum);
//        int sum=0,count=0;
//        while(n>0){
//            int rem=n%10;
//            sum+=rem;
//            count++;
//            n/=10;
//        }
//        System.out.println(sum + " "+count);
//        int n = sc.nextInt();
//        int original=n;
//        int rev=0;
//        while (n>0){
//            int rem=n%10;
//            rev=rev*10+rem;
//            n/=10;
//        }
//        if(original==rev){
//            System.out.println("Palindrome");
//        }
//        else {
//            System.out.println("Not Palindrome");
//        }

//        String str=sc.nextLine();
//        String reve="";
//        for(int i=str.length()-1;i>=0;i--){
//            reve+=str.charAt(i);
//        }
//        if(str.equals(reve)){
//            System.out.println("Palindrome");
//        }
//        else {
//            System.out.println("Not Palindrome");
//        }
//        int number=sc.nextInt();
//        int[] arr=new int[number];
//        for(int i=0;i<number;i++){
//            arr[i]=sc.nextInt();
//        }
//        int even=0;
//        int odd=0;
//        for(int i=0;i<number;i++){
//            if(arr[i]%2==0){
//                even++;
//            }
//            else{
//                odd++;
//            }
//        }
//        System.out.println(even + " "+ odd);

        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=n-1;i>=0;i--){
            System.out.print(arr[i] + " ");
        }
//        int key=sc.nextInt();
//        boolean found =false;
//        for(int i=0;i<n;i++){
//            if(arr[i]==key){
//                found=true;
//                break;
//            }
//        }
//        if(found){
//            System.out.println("Found");
//        }
//        else{
//            System.out.println("Not Found");
//        }

  }
}
