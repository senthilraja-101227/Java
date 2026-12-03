public class Dec3 {
    static void display(){
        System.out.println("Displayed1");
    }

    public static void main(String[] args) {
        display();
    }
}

class nonstatic{
    void display(){
        System.out.println("Displayed2");
    }

    public static void main(String[] args) {
        nonstatic ns=new nonstatic();
        ns.display();
    }
}
class diff{
    static void display(){
        System.out.println("Displayed3");
    }
}
class diff1{
    public static void main(String[] args) {
        diff.display();
    }
}

class sameclass{
    void display(){
        System.out.println("Displayed4");
    }
}
class nonstatic1{
    public static void main(String[] args) {
        sameclass sc=new sameclass();
        sc.display();
    }
}

