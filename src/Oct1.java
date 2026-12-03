import java.util.*;

public class Oct1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        Reverse String
//        String palindrome
//        Character frequency
//        Remove duplicate characters
//        First non-repeating character
//                Anagram
//        toCharArray()
//        Arrays.sort()
//        split(" ")
//        Longest word
//        String str=sc.nextLine();
//        String str1=sc.nextLine();
//        boolean isAnagaram=true;
//        if(str.length() != str1.length()){
//                  isAnagaram=false;
//        }
//        else {
//            for (int i = 0; i < str.length(); i++) {
//                char ch = str.charAt(i);
//                int count1 = 0;
//                int count2 = 0;
//
//                for (int j = 0; j < str.length(); j++) {
//                    if (ch == str.charAt(j)) {
//                        count1++;
//                    }
//                }
//                for (int j = 0; j < str1.length(); j++) {
//                    if (ch == str1.charAt(j)) {
//                        count2++;
//                    }
//                }
//                if (count1 != count2) {
//                    isAnagaram = false;
//                    break;
//                }
//            }
//        }
//            if(isAnagaram){
//                System.out.println("Anagram");
//            }
//            else {
//                System.out.println("Not Anagram");
//            }
//        String str=sc.nextLine();
//        String str1=sc.nextLine();
//        if(str.length() != str1.length()){
//            System.out.println("Not Anagram");
//        }
//        else {
//            char[] ch = str.toCharArray();
//            char[] ch1 = str1.toCharArray();
//            Arrays.sort(ch);
//            Arrays.sort(ch1);
//            if(Arrays.equals(ch,ch1)){
//                System.out.println("anagram");
//            }
//            else {
//                System.out.println("Not Anagram");
//            }
//        }
//        String str=sc.nextLine();
//        String[] words=str.split(" ");
//        for(int i=words.length-1;i>=0;i--){
//            System.out.print(words[i]);
//        }
//        System.out.println(words.length);
        String str=sc.nextLine();
        String[] words=str.split(" ");
        String longest="";
        int max=0;
        for(int i=0;i<words.length;i++){
            if(words[i].length()>max){
                max=words[i].length();
                longest=words[i];
            }

        }
        System.out.println(longest);
    }
}
