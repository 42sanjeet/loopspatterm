package loops.pattern;

import java.util.Scanner;

public class Table {





    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print(" ENTER THE table NO :- ");

        int n = input.nextInt();

        int i;

        for(i=1;i<=10;i++){
            int t = i*n;
            System.out.println(n + " * " +i+ " = " +t );
        }





    }


}
