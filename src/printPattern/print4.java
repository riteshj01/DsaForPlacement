package printPattern;

import java.util.Scanner;

public class print4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your first Number: ");
        int n = scanner.nextInt();
        for(int i=1;i<=n;i++){

            for(int j=1;j<=n;j++){
                if((n/2)+1==i || (n/2)+1==j){
                    System.out.print("* ");


                }else{
                    System.out.print("  ");
                }
                






            }
            System.out.println();

        }
    }
}
