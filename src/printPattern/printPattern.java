package printPattern;

import java.util.Scanner;

public class printPattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your first Number: ");
        int n = scanner.nextInt();
        for(int i=0;i<n;i++){
            int a = n;
            for(int j=0;j<=i;j++){
                System.out.print((char)(i+65)+" ");






            }
            System.out.println();

        }
    }
}
