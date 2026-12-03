import java.util.Arrays;
import java.util.Scanner;

public class sep19 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word1=sc.nextLine();
        String word2=sc.nextLine();
        if(word1.length()!=word2.length()){
            System.out.println("Not Anagram");
        }
        else {
            char[] arr1 = word1.toCharArray();
            char[] arr2 = word2.toCharArray();
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            if (Arrays.equals(arr1, arr2)) {
                System.out.println("Anagram");
            } else {
                System.out.println("Not Anagram");
            }
        }
//        boolean isAnagram=true;
//        if(word1.length()!=word2.length()){
//            System.out.println("Not Anagram");
//        }
//        else {
//            for (int i = 0; i < word1.length(); i++) {
//                int count1=0;
//                int count2=0;
//                char ch=word1.charAt(i);
//                for(int j=0;j<word1.length();j++){
//                    if(ch==word1.charAt(j)){
//                        count1++;
//                    }
//        }
//                for(int j=0;j<word2.length();j++){
//                    if(ch==word2.charAt(j)){
//                        count2++;
//                    }
//                }
//                if(count1!=count2){
//                    isAnagram=false;
//                    break;
//                }
//
//            }
//        }
//        if(isAnagram){
//            System.out.println("Anagram");
//        }
//        else {
//            System.out.println(" Not Anagram");
//        }
    }
}
