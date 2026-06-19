package looppractices;

import java.util.Scanner;

public class forloop {
    public static void main(String[] args){


        Scanner sc = new Scanner(System.in);

        System.out.println("enter the no ");
        int n = sc.nextInt();


//        int sum = 0;
  int sum = n*(n+1)/2;

        for (int i =0;i<=n;i++){
//            sum = sum + i;

        }
        System.out.println("sum of n natural no  " + sum);




    }




}
