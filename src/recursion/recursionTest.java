package recursion;

import java.util.Scanner;

public class recursionTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //int n = scanner.nextInt();
        //print2(n);
        //int ans = pow(2,7);
        //System.out.println(ans);
        int ans = hcf(40,16);
        System.out.println(ans);

    }
    public static void print(int n){
        
        if(n==0)return;
        System.out.println(n);

        print(n-1);
    }
    public static  void print2(int n){
        if(n==0)return;
        System.out.println(n);
        print2(n-1);
        if(n!=1)System.out.println(n);
    }
    public static int pow(int a,int b){
        int ans=a;
        for (int i=0;i<b-1;i++){
            ans*=a;

        }
        return ans;
    }
    public static int hcf(int a,int b){
        int ans = 0;
        int len = 0;

        if(a>b){
            len = a;
            a=b;
            b=len;
        }
        for(int i=a;1<=a;i--){
            if(a%i==0 && b%i==0){
                return ans=i;


            }

        }

    return ans;}
}
