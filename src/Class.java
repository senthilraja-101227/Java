class ApplicationForm {

    //it is a collection of fields and methods
    String name;
    int rollno;
    String department;
    public void display(){
        System.out.println(name);
        System.out.println(rollno);
        System.out.println(department);//these are members of a class
 }

    public static void main(String[] args) {
        ApplicationForm subasri=new ApplicationForm();
        subasri.name="Subasri R";
        subasri.rollno=30;
        subasri.department="cse";
        subasri.display();
    }
}
