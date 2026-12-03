

//Single SingleInheritance
//public class Oct16 {
//    public static void main(String[] args) {
//        Daughter daughter=new Daughter();
//        System.out.println(daughter.gender);
//        daughter.display();
//        daughter.display1();
//    }
//}
//class Mother{
//    char gender='F';
//    void display(){
//        System.out.println("Someone Called me");
//    }
//}
//class Daughter extends Mother{
//    void display1(){
//        System.out.println("I called you!!!");
//    }
//}


//Multi level inheritance
//
//class MultilevelInheritance{
//    public static void main(String[] args) {
//        Son son=new Son();
//        System.out.println(son.gender);
//        son.display();
//    }
//}
//class GrandMother{
//    char gender='F';
//    void display(){
//        System.out.println("Goodd Morninggg!!");
//    }
//}
//class Father extends GrandMother{
//    char gender='M';
//}
//class Son extends Father{
//
//}


//Hierarchical Inheritance
class hierarchicalInheritance{
    public static void main(String[] args) {
        Daughter daughter=new Daughter();
        System.out.println(daughter.gender);
        daughter.print();
        Son son=new Son();
        System.out.println(son.gender);
        son.print();
    }
}
class Father{
    char gender='M';
    void print(){
        System.out.println("I am the Father");
    }
}
class Daughter extends Father{
    char gender='F';
}
class Son extends Father{

}