public class Classobjects {
    int age=18;
    int rollno=30;
    void display(){
        System.out.println("Hello");
    }
    Classobjects(int a,int b){
        System.out.println("This is constructor");
        System.out.println(a+ " "+b);
    }
}
class Class{
    public static void main(String[] args) {
        Classobjects obj=new Classobjects(5,5);
        obj.display();
        System.out.println(obj.age);
    }
}

