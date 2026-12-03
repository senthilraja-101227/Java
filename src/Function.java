public class Function {
    public static void main(String[] args) {
      add();
      sub(40,20);
      System.out.println(add1());
        System.out.println(sub1(40,20));
        naturalnumbers(5);
    }
    public static void add(){//without parameter ,void
        int a=10;
        int b=15;
        int c=a+b;
        System.out.println(c);
    }
    public static void sub(int n1,int n2){//void,with parameter
        int n3=n1-n2;
        System.out.println(n3);
    }
    public static int add1(){//return type int,without parameter
        int a1=2;
        int b1=4;
        int c1=a1+b1;
        return c1;
    }
    public static int sub1(int n4,int n5){//void,with parameter
        int n6=n4-n5;
        return n6;
    }
    //print natural numbers by recursion
    public static void naturalnumbers(int nat){
       //base case
        if(nat==1){
            System.out.println(1);
        }
        else {
            naturalnumbers(nat-1);
            System.out.println(nat);
      }
    }
}
//fn inside cls --method
//fn outside cls --fn


/*fn definition,fn call
 */
