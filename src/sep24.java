import java.util.*;

public class sep24 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
//        String str=sc.nextLine();
//        String[] arr=str.split(" ");
//        String longest="";
//        for(int i=0;i<arr.length;i++){
//            if(arr[i].length()> longest.length()){
//                longest=arr[i];
//            }
//        }
//        System.out.println(longest);

      /*  //Even/odd
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }

        //reverse a number
        int n1=sc.nextInt();
        int rev=0;
        while (n1>0){
            int rem=n1%10;
            rev=rev*10+rem;//i have ques here like we have used rem inside the loop to change every time and rev outside the loop to
            // store all element one by one am i crt
            n1/=10;
        }
        System.out.println(rev);

        //palindrome
        int n2=sc.nextInt();
        int original=n2;
        int rev1=0;
        while(n2>0){
            int rem=n2%10;
            rev1=rev1*10+rem;
            n2/=10;
        }
        if(original==rev1){
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not Palindrome");
        }

        //prime
        int n3=sc.nextInt();
        boolean isPrime=true;
        if(n3<2){
           isPrime=false;
        }
        for(int i=2;i<n3;i++){
            if(n3%i==0){
                isPrime=false;
                break;
            }
        }
        if(isPrime){
            System.out.println("Prime");
        }
        else {
            System.out.println("Not Prime");
        }

        //Factorial
        int n4=sc.nextInt();
        int fact=1;
        for(int i=2;i<=n4;i++){
            fact*=i;
        }
        System.out.println(fact);

        //Fibonacci
        int n5= sc.nextInt();
        int f0=0;
        int f1=1;
        if(n5==1){
            System.out.println(f0);
        }
        else if(n5==2){
            System.out.println(f0 + " "+ f1);
        }
        System.out.print(f0 + " "+ f1+" ");
      for(int i=2;i<n5;i++) {

          int next = f0 + f1;
          f0 = f1;
          f1 = next;
          System.out.print(next+" ");
      }

        //sum/count digits
        int n6=sc.nextInt();
        int sum=0;
        int count=0;
        while (n6>0){
            int rem=n6%10;
            sum+=rem;
            n6/=10;
            count++;
        }
        System.out.println(sum + " "+ count);

        //gcd,lcm
        int n7=sc.nextInt();
        int n8=sc.nextInt();
        int gcd=0;
        for(int i=1;i<=Math.min(n7,n8);i++){
            if(n7%i==0 && n8%i==0){
                gcd=i;
            }
        }
        System.out.println("GCD "+gcd);
        int lcm=n7*n8/gcd;
        System.out.println("LCM "+lcm);*/

    //perfect number
//    int n9=sc.nextInt();
//    int original1=n9;
//    int sum1=0;
//    if(n9==0){
//        System.out.println("Not Perfect");
//    }
//    for(int i=1;i<n9;i++){
//        if(n9%i==0){
//            sum1+=i;
//        }
//    }
//    if(original1==sum1){
//        System.out.println("Perfect number");
//    }
//    else{
//        System.out.println("Not Perfect");
//    }

//        int n10=sc.nextInt();
//        int userip=n10;
//        int sum2=0;
//        if(n10<0){
//            System.out.println("Not strong");
//        }
//        while(n10>0){
//            int fact1=1;
//            int rem=n10%10;
//            n10/=10;
//            for(int i=1;i<=rem;i++){
//                fact1 *= i;
//            }
//            sum2+=fact1;
//
//        }
//        if(userip==sum2 && sum2!=0){
//            System.out.println("Strong");
//        }
//        else {
//            System.out.println("Not strong");
//        }


        int n11=sc.nextInt();
        int userip1=n11;
        int sum=0;
        int digit=0;
        if(n11<=0) {
            System.out.println("Not Armstrong");
        }
        else{
            int temp=n11;
            while(temp>0) {
                digit++;
                temp /= 10;
            }
        }
        while(n11>0){
            int rem=n11%10;

            int cube= (int) Math.pow(rem,digit);
           // int cube=rem*rem*rem;
            sum+=cube;
            n11/=10;
        }
        if(userip1==sum){
            System.out.println("Armstrong");
        }
        else {
            System.out.println("Not Armstrong");
        }
    }
}



