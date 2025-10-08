package string;

public class palindrome {
    public static void main(String[] args) {
        boolean b = p("hello a ollleh");
        System.out.println(b);


    }
    public static boolean p(String a ){
        int start = 0;
        int end = a.length();
        String s = "";
       for(int i=0;i<end;i++){
           if(a.charAt(i)!=' '){
               s+=a.charAt(i);

           }

       }
       int sL= s.length()-1;
       for(int i=0;i<s.length()/2;i++){
           if(s.charAt(i)!=s.charAt(sL-i)){
               return false;
           }

       }
       return true;


    }
}
