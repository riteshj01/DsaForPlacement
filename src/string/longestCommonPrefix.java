package string;

public class longestCommonPrefix {
    public static String longest(String[] arr) {
        String res = arr[0];
        for (int i = 1; i < arr.length; i++) {
            res = commonWord(res,arr[i]);


        }
        return res;


    }
    public  static String commonWord(String a , String b){
        int len = Math.min(a.length(),b.length());
        StringBuilder stringBuilder = new StringBuilder();
        for(int i = 0; i<len;i++){
            if(a.charAt(i)==b.charAt(i)){
                stringBuilder.append(a.charAt(i));

            }else {
                break;
            }
        }
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        String[] arr = {"hello","hell" ,"hello"};
        String a = longest(arr);
        System.out.println(a);
    }

}
