//class AppForm{
//    String name;
//    int rollno;
//    public void display(){
//        System.out.println(name);
//        System.out.println(rollno);
//    }
//    public void setValue(String str,int num){
//        name=str;
//        rollno=num;
//    }
//}
//
//public class Oct11 {
//    public static void main(String[] args) {
//        AppForm obj=new AppForm();
////        obj.name="subasri";
////        obj.rollno=330;
//        obj.setValue("subasri",330);
//        obj.display();
//    }
//}


//class AppForm{
//   private String name;
//   private int rollno;
//    public void display(){
//        System.out.println(name);
//        System.out.println(rollno);
//    }
//    public void setValue(String str,int num){
//        name=str;
//        rollno=num;
//    }
//    public String getValue(){
//       return name;
//    }
//}
//
//public class Oct11 {
//    public static void main(String[] args) {
//        AppForm obj=new AppForm();//Constructor which is the same as class name ,contructor called when the pbject is created,parametrized constructor,default constructor
////        obj.name="subasri";
////        obj.rollno=330;
//        obj.setValue("subasri",330);
//        obj.display();
//        System.out.println(obj.getValue());
//    }
//}


class AppForm {
    String name;
    int rollno;

    public void display() {
        System.out.println(name);
        System.out.println(rollno);
    }

    AppForm(String str,int num) {
       // System.out.println("This is contructor");
        name=str;
        rollno=num;
    }
}
    class Constructor{
    public static void main(String[] args) {
        AppForm obj=new AppForm("subasri",330);
//        obj.name="subasri";
//        obj.rollno=330;
//        obj.display();
        System.out.println(obj.name);
        System.out.println(obj.rollno);
    }
}