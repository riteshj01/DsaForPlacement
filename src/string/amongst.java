package string;

import java.util.Arrays;

public class amongst {
    public static void main(String[] args) {
        String[] arr = {"hello","hellowe","pellowew"} ;
        sort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);

        }

    }
    public static void sort(String[] arr){
        Arrays.sort(arr);

    }

    public static String amongCommon(String[] arr ){
        int inu = arr[0].length();
        String ans = "";
        for(int i=1;i<arr.length;i++){
            for(int j=0;j<inu;j++){
                if(arr[i].charAt(j)==ans.charAt(j)){
                    if(ans.charAt(j)!=arr[i].charAt(j)){
                        ans+=arr[i].charAt(j);

                    }

                }
            }
        }
        return ans;

    }
}
