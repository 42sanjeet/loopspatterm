package looppractices;

import java.util.Scanner;

public class DoWhileLoop {

    public static void main(String[] args ){


        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no ");
        int n = sc.nextInt();

//        int sum =0;
//
//        int i = 0;
//
//        do{
//            sum = sum+i;
//
//            System.out.println("hello");
//            i++;
//        }while(i==n);
//
//        System.out.println("sum of n natural  no is  "  + sum);

        int i=1;

        do{
            System.out.println(n + " X " +i+  " = " + (n*i) );
            i++;

        }while(i<=10);

    }
}
