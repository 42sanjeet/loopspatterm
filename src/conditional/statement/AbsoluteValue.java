package conditional.statement;

import java.util.Scanner;

public class AbsoluteValue {


    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the no ");

        int abs = sc.nextInt();


        if (abs<0){
            abs = abs*(-1);
        }
        System.out.println(abs);
    }
}

/*
package conditional.statement;


import java.util.Scanner;

public class question {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no ");
        int n = sc.nextInt();

        if (n>0){
            System.out.println(" is already an absolute value "  + n);

        }else if(n<0){
            n = n*(-1);

            System.out.println(" is a absolute value " + n);

        }




        sc.close();

    }

}
/**/