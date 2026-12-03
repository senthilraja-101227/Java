import java.util.*;

public class Oct2 {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
//        String str=sc.nextLine();
//
//        for(int i=0;i<str.length();i++){
//            char ch=str.charAt(i);
//
//            int count=0;
//            for(int j=0;j<str.length();j++){
//                if(ch==str.charAt(j)){
//                    count++;
//                }
//
//            }
//            if(count>1){
//                System.out.println(ch);
//                break;
//            }
//        }

//        String str=sc.nextLine();
//        int max=0;
//        char bch = ' ';
//        boolean[] visited=new boolean[str.length()];
//        for(int i=0;i<str.length();i++) {
//            if (visited[i]) {
//                continue;
//            }
//            char ch = str.charAt(i);
//            int count = 0;
//
//            for (int j = 0; j < str.length(); j++) {
//                if (ch == str.charAt(j)) {
//                    count++;
//                    visited[j] = true;
//                }
//            }
//            if (count > max) {
//                max = count;
//                bch = ch;
//            }
//        }
//        System.out.println(bch + " " + max);

        //String str=sc.nextLine();

//        int max=0;
//        int secondmax=0;
//        char mch=' ';
//        char smch=' ';
//        boolean[] visited=new boolean[str.length()];
//        for(int i=0;i<str.length();i++) {
//            if (visited[i]) {
//                continue;
//            }
//            int count=0;
//            char ch = str.charAt(i);
//            for (int j = 0; j < str.length(); j++) {
//                if (ch == str.charAt(j)) {
//                    visited[j] = true;
//                    count++;
//                }
//            }
//
//            if (count > max) {
//                secondmax = max;
//                max = count;
//                smch = mch;
//                mch = ch;
//            } else if (count != max && count > secondmax) {
//                secondmax = count;
//                smch = ch;
//            }
//        }
//            System.out.print(smch + " "+secondmax);
//

        String str=sc.nextLine();
        for(int i=0;i<str.length();i++){
            int count=1;
            char ch=str.charAt(i);
                if (ch == str.charAt(i+1)) {
                    count++;
                }
            System.out.print(ch + " "+ count);
            }



    }
}
