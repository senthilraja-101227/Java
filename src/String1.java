import java.util.*;

public class String1
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        String str=sc.nextLine();
//        String rev="";
//        boolean isPalindrome=true;
//        for(int i=str.length()-1;i>=0;i--){
//            rev+=str.charAt(i);
//        }
//        if(str.equals(rev)){
//            System.out.println("Palindrome");
//        }
//        else{
//            System.out.println("Not Palindrome");
//        }

//        String str=sc.nextLine();
//        int count=0;
//        for(int i=0;i<str.length();i++){
//            char ch=str.charAt(i);
//            ch=Character.toLowerCase(ch);
//            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
//                count++;
//            }
//        }
//        System.out.println(count);
        //String str=sc.nextLine();
//        String rev="";
//        for(int i=str.length()-1;i>=0;i--){
//            rev+=str.charAt(i);
//        }
//        System.out.println(rev);
        String str=sc.nextLine();
        int count=0;
        char ch=sc.next().charAt(0);
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == ch){
                count++;
            }
        }
        System.out.println(count);
    }
}
