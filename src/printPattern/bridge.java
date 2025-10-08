package printPattern;

import java.util.Scanner;

public class bridge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your Number: ");
        int n = scanner.nextInt();
        int sp=1;
        for(int i=1;i<=n-1;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("* ");

            }
            for (int j=1;j<=sp;j++){
                System.out.print("  ");
            }
            for (int j=1;j<=n-i;j++){
                System.out.print("* ");
            }
            sp+=2;
            System.out.println();
        }
    }
}
