//import java.util.Arrays;
//import java.util.Scanner;
//
//public class Oct12 {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        int n=sc.nextInt();
//        int arr[]=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        for(int i=0;i<n-1;i++){
//            int flag=0;
//            for(int j=0;j<n-1-i;j++){
//                if(arr[j]>arr[j+1]){
//                    int temp=arr[j];
//                    arr[j]=arr[j+1];
//                    arr[j+1]=temp;
//                    flag=1;
//                }
//            }
//            if(flag==0){
//                break;
//            }
//        }
////        System.out.println(Arrays.toString(arr));
//        for(int i=0;i<n;i++){
//            System.out.println(arr[i]);
//        }
//    }
//}


//class Animal{
//    int legs=4;
//    void eat(){
//        System.out.println("Iam eating");
//    }
//}
//class Dog extends Animal{
//    boolean isBark=true;
////    int legs=3;--->method overriding
//}
//class Inheritance{
//    public static void main(String[] args) {
//        Dog dog=new Dog();
//        System.out.println(dog.isBark);
//        System.out.println(dog.legs);
//        dog.eat();
//    }
//}

class Maths{
    void add(){
        int a=4;
        int b=4;
        System.out.println(a+b);
    }
    void add(int c,int d){
        System.out.println(c+d);
    }
}
class Polymorphism{
    public static void main(String[] args) {
        Maths maths=new Maths();
        maths.add();
        maths.add(5,5);
    }
}