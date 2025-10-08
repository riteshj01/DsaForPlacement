package string;

import java.util.Arrays;



public class anagram
{
    public static void main(String[] args) {
boolean f=anagram1("amanc","namac");
        System.out.println(f);


    }
    public static boolean anagram1(String a,String b){
        if(a.length()!=b.length()){
            return false;
        }
        char[] arrA=a.toCharArray();
        char[] arrB = b.toCharArray();
        Arrays.sort(arrA);
        Arrays.sort(arrB);
        int len=arrA.length;
        int st =0;
        while(st<len){
            if(arrA[st]!=arrB[st]){
                return false;
            }
            st++;
        }

        return true;

    }
    public static boolean anagram2(String a, String b){
        if(a.length()!=b.length()){
            return false;
        }
        int len=a.length();
        int st=0;
        int[] freq = new int[26];
        while(st<freq.length){
            char chA = a.charAt(st);
            int freqA = chA-97;
            freq[freqA]+=1;

            char chB = b.charAt(st);
            int freqB = chB-97;
            freq[freqB]-=1;

            st++;

        }
        int freqC=0;
        while(freqC<freq.length){
            if(freq[freqC]!=0){
                return false;
            }
        }

        return true;

    }

}
