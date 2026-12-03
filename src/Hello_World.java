import java.util.Date;
import java.util.Scanner;

public class Hello_World {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //PRIMITIVE DATA TYPES

        //byte age=18;//if less space go with this(-128 to 127)
        //short(-32k to 32k)
//        int age=18;//(-2B to 2B) if we need more than this long add L 1000000000L at last
//        float mark =95.5f;//in java default they assume decimal point as double so add f at last for float
//        double range=76.3456789;
//        boolean present=true;
//        char grade='A';
//        System.out.println(present);


        //REFERENCE DATA TYPES
        //We need to say to allocate data by using new keyword
//        Date today=new Date();
//        System.out.println(today);

        //operator precedence /,* --> +,-
        //operator precedence !,&&,||
//        int num=5;
//        int fact=1;
//        for(int i=1;i<=num;i++){
//            fact*=i;
//        }
//        System.out.println(fact);
//        int number=sc.nextInt();
//        int sum=0;
//       for(int i=1;i<number;i++){
//            if(number % i==0){
//                sum+=i;
//            }
//        }
//
//        if(sum==number){
//            System.out.println("Perfect");
//        }
//        else{
//            System.out.println("Not perfect");
//        }
//        int number1 = sc.nextInt();
//        int number2 = sc.nextInt();
//        int power=1;
//        for(int i=1;i<=number2;i++){
//           power*=number1;
//
//}
//        System.out.println(power);
//          int power= (int) Math.pow(number1,number2);
//
//        System.out.println(power);
//        int gcd=0;
//        for (int i = 1; i <= Math.min(number1, number2); i++) {
//            if (number1 % i == 0 && number2 % i == 0) {
//                 gcd=i;
//            }
//
//        }
//        System.out.println("GCD is : " + gcd);
//       int lcm=(number1*number2)/gcd;
//        System.out.println("LCM" + lcm);


        //Strong number
        int number=sc.nextInt();
        int original=number;
        int sum=0;
        while (number>0){
            int rem=number%10;
            int fact=1;
            for(int i=2;i<=rem;i++){
                fact*=i;
            }
            sum+=fact;
            number/=10;
        }
        if(sum==original) {
            System.out.println("Strong");
        }
        else{
            System.out.println("Not Strong");
        }
    }
}
