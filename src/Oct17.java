//public class Oct17 {
//    public static void main(String[] args) {
//        SI si=new SI();
//        si.display();
//        System.out.println(si.name);
//    }
//}
//class SingleInheritance{
//    void  display(){
//        System.out.println("hello");
//    }
//    String name="subasri";
//}
//
//class SI extends SingleInheritance{
//
//}

//class Multilevel{
//    public static void main(String[] args) {
//        level3 l3=new level3();
//        System.out.println(l3.level);
//        l3.print();
//    }
//}
//class level1{
//    int level=1;
//    void  print(){
//        System.out.println("Woohoohh..! You passed the round");
//    }
//}
//class level2 extends level1{
//    int level=2;
//}
//class level3 extends level2{
//    int level=3;
//}

//Abstract -- not possible to create object we need to inherit we create new class by extending abstract class then creating a object for that new class and access it

abstract class learning{
    //abstract method are declared defintion should be in extended cls
    abstract void display();
}
class AbsObj extends learning{
    void display(){
        System.out.println("Content defined here");
    }
}
class abstractLeaning{
    public static void main(String[] args) {
        AbsObj obj=new AbsObj();
        obj.display();
    }
}