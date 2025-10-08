package printPattern;

import java.util.Scanner;

public class print5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your first Number: ");
        int n = scanner.nextInt();
        for(int i=1;i<=n;i++){

            for(int j=1;j<=n;j++){
                if((j==i) || (n+1-i)==j){
                    System.out.print("* ");


                }else{
                    System.out.print("  ");
                }






            }
            System.out.println();

        }
    }
}
