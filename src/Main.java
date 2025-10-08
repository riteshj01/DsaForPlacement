import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your first Number: ");
        int a = scanner.nextInt();
        System.out.print("please enter your second Number: ");
        int b = scanner.nextInt();
        for(int i=0;i<a;i++){
            for(int j=0;j<a;j++){
                if(i%2==0 || i==0){
                    System.out.print((char)(j+65)+" ");

            }else{
                    System.out.print((char)(j+97)+" ");
                }



            }
            System.out.println();

        }


        }
    }
