package string;

import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your: ");
        String input = scanner.next();
        String str = "";
        for(int i=0;i<input.length();i++){
            str=input.charAt(i)+str;
            System.out.println(str);
        }

    }
    public static void reverse2(String s){
        String[] arr = s.split(" ");
        String str = "";
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i].length()==0){
                continue;
            }
            if(str.length()==0){
                str+=arr[i];
            }else{
                str += " "+arr[i];
            }
        }

    }
}
