package string;

import java.util.Scanner;

public class substring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your number");
        String n = scanner.next();
        for(int i=0;i<n.length();i++){
            for(int j=i+1;j<=n.length();j++){
                System.out.println(n.substring(i,j));
            }
        }

    }
}
