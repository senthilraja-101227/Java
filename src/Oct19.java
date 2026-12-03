//class Statickeyword{
//    public static void main(String[] args) {
////        FirstBorn fb=new FirstBorn();
////        System.out.println(fb.age);
//        System.out.println(FirstBorn.age);
//        SecondBorn.age=20;
//        System.out.println(FirstBorn.age);
//        System.out.println(SecondBorn.age);
////        SecondBorn sb=new SecondBorn();
////        System.out.println(sb.age);
//    }
//}
//
//class FirstBorn{
//    static int age=30;
//    void disp(){
//        System.out.println("Hello");
//    }
//}
//
//class SecondBorn extends FirstBorn{
//    // static int age=20;
//}


class newthings{
    public static void main(String[] args) {
        for(int i=0;i< args.length;i++){
            System.out.println(args[i]);
        }
        Thing1 t1=new Thing1();
        t1.play();

    }
}
class Thing1{
    final int age=20;
    //age=18; //constant it cannot be changed when i assign to variabled if i give final to methods then it cannot be override

    final void play(){
        System.out.println("Play");
    }
}
class Thing2 extends Thing1{
//    void play(){
//        System.out.println("hello");//it shows error
//    }
}