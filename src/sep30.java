import java.util.*;

public class sep30 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //first non repeating
//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        boolean[] visited=new boolean[n];
//        for(int i=0;i<n;i++){
//            if(visited[i]){
//             continue;
//            }
//            int count=0;
//            for(int j=0;j<n;j++)
//                if(arr[i]==arr[j]){
//                   count++;
//                    visited[j]=true;
//                }
//            if(count==1){
//                System.out.print(arr[i]);
//                break;
//            }
//        }



//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        boolean[] visited=new boolean[n];
//        for(int i=0;i<n;i++){
//            if(visited[i]){
//             continue;
//            }
//            int count=0;
//            for(int j=0;j<n;j++)
//                if(arr[i]==arr[j]){
//                   count++;
//                   visited[j]=true;
//                }
//            if(count>1){
//                System.out.print(arr[i]);
//            }
//        }


//        int n=sc.nextInt();
//        int[] arr=new int[n];
//        for(int i=0;i<n;i++){
//            arr[i]=sc.nextInt();
//        }
//        int repeating=-1;
//        for(int i=0;i<n;i++){
//            for(int j=i+1;j<n;j++)
//                if(arr[i]==arr[j]){
//                  repeating=arr[j];
//                  break;
//                }
//            if(repeating!=-1){
//              break;
//            }
//        }
//        System.out.println(repeating);
//

//        String str=sc.nextLine();
//        for(int i=str.length()-1;i>=0;i--){
//            System.out.println(str.charAt(i));
//        }
//        String str=sc.nextLine();
//        String rev="";
//        for(int i=str.length()-1;i>=0;i--){
//           rev+=str.charAt(i);
//        }
//        if(rev.equals(str)){
//            System.out.println("Palindrome");
//        }
//        else {
//            System.out.println("Not Palindrome");
//        }

//        String str=sc.nextLine();
//        boolean[] visited=new boolean[str.length()];
//        for(int i=0;i<str.length();i++){
//            if(visited[i]){
//                continue;
//            }
//            char ch=str.charAt(i);
//            int count=1;
//            for(int j=i+1;j<str.length();j++){
//                if(ch==str.charAt(j)){
//                    count++;
//                    visited[j]=true;
//                }
//            }
//            System.out.println(ch+" "+count);
//        }
//        String str=sc.nextLine();
//        boolean[] visited=new boolean[str.length()];
//        for(int i=0;i<str.length();i++){
//            if(visited[i]){
//                continue;
//            }
//            char ch=str.charAt(i);
//            for(int j=i+1;j<str.length();j++){
//                if(ch==str.charAt(j)){
//                    visited[j]=true;
//                }
//            }
//            System.out.print(ch);
//        }
//        String str=sc.nextLine();
//        boolean[] visited=new boolean[str.length()];
//        for(int i=0;i<str.length();i++){
//            if(visited[i]){
//                continue;
//            }
//            char ch=str.charAt(i);
//            int count=1;
//            for(int j=i+1;j<str.length();j++){
//                if(ch==str.charAt(j)){
//                    count++;
//                    visited[j]=true;
//                }
//            }
//            if(count==1){
//                System.out.println(ch);
//                break;
//            }
//        }


//        String str=sc.nextLine();
//        boolean[] visited=new boolean[str.length()];
//        for(int i=0;i<str.length();i++){
//            if(visited[i]){
//                continue;
//            }
//            char ch=str.charAt(i);
//            int count=1;
//            for(int j=i+1;j<str.length();j++){
//                if(ch==str.charAt(j)){
//                    count++;
//                    visited[j]=true;
//                }
//            }
//            System.out.println(ch+" "+count);
//        }
        String str=sc.nextLine();
        boolean[] visited=new boolean[str.length()];
        for(int i=0;i<str.length();i++){
            if(visited[i]){
                continue;
            }
            char ch=str.charAt(i);
            for(int j=i+1;j<str.length();j++){
                if(ch==str.charAt(j)){
                    visited[j]=true;
                }
            }
            System.out.print(ch);
        }

    }
}
