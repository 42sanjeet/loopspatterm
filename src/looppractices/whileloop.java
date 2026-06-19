package looppractices;


import java.util.*;
public class whileloop {
    public static void main(String[] args ){

        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no ");
        int n = sc.nextInt();



       // int sum = 0;

//        int i =0;
//        while(i<=n) {
//            sum = sum+i;
//            i++;
//
//        }
//        System.out.println(" sum of n natural no is " + sum);


        int i = 1;
        while(i<=10){
            System.out.println(n + " X " +i+  " = " + (n*i) );
            i++;


        }


    }
}
