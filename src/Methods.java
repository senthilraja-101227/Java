public class Methods {
    public static void main(String[] args) {
        display();
        add(5,5);
        System.out.println(add1(5,5));
        System.out.println(add2());
        natural(4);
    }
    int rollno=30;
    String name="subasri";
    public static void display(){
        int a=10;
        int b=5;
        System.out.println(a+b);
    }//void,no parameters
    public static void add(int a,int b){
        System.out.println(a+b);
    }//void, with parameters
    public static int add1(int a,int b){
        return a+b;
    }//non void,with parameters
    public static int add2() {
        int a = 10;
        int b = 1;
      return a+b;
    }
    public static void natural(int n){
        if(n==1){
            System.out.print(1);
        }
        else {
            System.out.print(n+" ");
            natural(n-1);
        }
    }
}

