//import java.util.logging.Level;
//
//interface Playable{
//    abstract void play();
//}
//class Guitar implements Playable{
//    public void play(){
//        System.out.println("Guitar Played");
//    }
//}
//class Piano implements Playable{
//    public void play(){
//        System.out.println("Piano Played");
//    }
//}
//class Mainmethod{
//    public static void main(String[] args) {
//        Guitar guitar=new Guitar();
//        guitar.play();
//        Piano piano=new Piano();
//        piano.play();
//    }
//}
//
//abstract class Learning{
//    abstract void display();
//}
//class Level1 extends Learning{
//    void display(){
//        System.out.println("helloo");
//    }
//}
//
//class Abstract{
//    public static void main(String[] args) {
//        Level1 l1=new Level1();
//        l1.display();
//    }
//}



//multiple inheritance

interface Parent1{
    abstract void speak();
    abstract void hear();
}
interface Parent2{
    abstract void speak();
    abstract void hear();
}

class Child implements Parent1,Parent2{
    public void speak(){
        System.out.println("I am speaking");
    }
    public void hear(){
        System.out.println("I am hearing");
    }
}

class Output{
    public static void main(String[] args) {
        Child c=new Child();
        c.hear();
        c.speak();
    }
}