import java.util.Scanner;

public class Oct29 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try {
            int num = sc.nextInt();
        }
        catch (Exception exp) {
            System.out.println(exp);
        }
        System.out.println("Program was executed");
    }
}
