package printPattern;

import java.util.Scanner;

public class zoom {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your number");
        int n=scanner.nextInt();
        for(int i=1;i<=(n*2)-1;i++){
            for (int j=1;j<=(n*2)-1;j++){
                int a=i,b=j;
                if(i>n)a=n*2-i;
                if(j>n)b=n*2-j;
                System.out.print(Math.min(a,b)+" ");
            }
            System.out.println();

        }


    }
}
