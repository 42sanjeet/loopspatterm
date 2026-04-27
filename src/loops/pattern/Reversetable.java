package loops.pattern;


import java.util.*;

public class Reversetable {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the reverse order no ");

        int n = sc.nextInt();

        System.out.println("enter the til the  no ");

        int t = sc.nextInt();

        int i;

        if(n>t) {

            for (i = n; i >= t; i--) {
                System.out.println(i);
            }
        }
        else{
            System.out.println("no shold be greater than t ");
        }


    }



}
