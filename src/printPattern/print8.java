package printPattern;

import java.util.Scanner;

public class print8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your first Number: ");
        int n = scanner.nextInt();

        for(int i=1;i<=n;i++){
            int c = 1;



            for(int j=1;j<=i;j++){
                System.out.print(c + " ");


                c+=2;



            }

            System.out.println();

        }
    }
    }

