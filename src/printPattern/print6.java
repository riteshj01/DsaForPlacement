package printPattern;

import java.util.Scanner;

public class print6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your first Number: ");
        int n = scanner.nextInt();
        int c = 1;
        for(int i=1;i<=n;i++){



            for(int j=1;j<=i;j++){
                System.out.print(c+" ");


                c++;



            }

            System.out.println();

        }
    }
}
