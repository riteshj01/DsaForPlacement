package printPattern;

import java.util.Scanner;

public class diamondPattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your number: ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for (int k =1;k<=i*2-1;k++){
                System.out.print("* ");
            }
            System.out.println();

        }
        int nst = (n*2)-3;
        for (int i = 1; i <n ; i++) {
            for (int j = 1; j <i+1 ; j++) {
                System.out.print("  ");

            }
           for (int j =1;j<=nst;j++){
               System.out.print("* ");
           }
           nst-=2;
            System.out.println();


        }
    }
}
