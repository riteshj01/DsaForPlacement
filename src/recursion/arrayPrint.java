package recursion;

import java.util.ArrayList;
import java.util.List;

public class arrayPrint {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6,6};
       //arrayP(arr,0);
       boolean b = target(arr,7,0);
        System.out.println(b);


    }
    public static void arrayP(int[] arr,int index){
        if(index==arr.length)return;
        arrayP(arr,index+1);
        System.out.println(arr[index]);

    }
    public static boolean target(int[] arr,int target, int index){
        if(index==arr.length)return false;
        if(target==arr[index])return true;
        target(arr,target,index+1);
        return true;

    }
    public static int tar(int[] arr,int target,int low ,int h){
        if(low>h)return 1;
        int mid=low+(h-low)/2;
        if(arr[mid]==target)return mid;
        else if(arr[mid]>target) return tar(arr,target,low,h-1);
        else return tar(arr,target,low+1,h);

    }
    public static int repeat(int[] arr,int index){
        if(arr[index]!=arr[index+1])return 1;
        return 1;

    }
    public static void generate(int n,String s,List<String>ans ,int r ,int l){
        if(n==r) {
            ans.add(s);
            return;
        }
       if(l<n) generate(n,s+"(",ans,r,l+1);
       if(r<l)generate(n,s+")",ans,r+1,l);


    }
    public static List<String> generateParenthesis(int n ){
        List<String> str = new ArrayList<>();
        generate(n,"",str,0,0);
        return str;


    }

}
