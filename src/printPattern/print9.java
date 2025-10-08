package printPattern;

import java.util.Scanner;

public class print9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter Number: ");
        int n = scanner.nextInt();

        for(int i=1;i<=n;i++){
            int c = n;
            for (int j = 1; j<=n; j++) {
                if(c==(n-i)+1) {
                    System.out.print("*");

                }else{
                    System.out.print("  ");

                }




            }

            System.out.println();
        }
    }
}
