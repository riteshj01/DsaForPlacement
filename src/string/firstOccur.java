package string;

public class firstOccur {
    public static void main(String[] args) {
        int i = occur("helloStack","Stack");
        //System.out.println(i);
        int j =lengthOfLastWord("joy of missing");
        System.out.println(j);


    }
    public static int occur(String heyStack,String needle){
        if(heyStack.length()<needle.length()){
            return -1;
        }
        for(int i=0;i<=heyStack.length()-needle.length();i++){
            if((heyStack.substring(i,needle.length()+i).equals(needle))){
                return i;
            }
        }
        return -1;
    }
    public static int lengthOfLastWord(String s) {
        int ans = 0;
        for(int i=s.length()-1;0<=s.length()-1;i--){
            if(s.charAt(i)==' '){
                continue;
            }
            if(s.charAt(i)!=' '){
                ans++;


            }else {
                break;
            }


        }
        return ans;

    }
}
