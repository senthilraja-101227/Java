//class Keyword{
//    public static void main(String[] args) {
//        City city=new City();
//        city.print();
//    }
//}
//class TamilNadu{
//    String city="Sivaganga";
//    void print(){
//        System.out.println("A city");
//    }
//}
//class City extends TamilNadu{
//    void print(){
//        super.print();//to print the content in parent class
//    }
//}
class Keyword{
    public static void main(String[] args) {
        LearingKeywords lk=new LearingKeywords();
        lk.print(20,"subasri");
        System.out.println(lk.age + " "+ lk.name);
    }
}
class LearingKeywords{
    int age;
    String name;
    void print(int age,String name){
       this.age=age;
       this.name=name;
    }
}
