package looppractices;

import java.util.Scanner;

public class reverseno {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the reverseing from  n ");
        int n = sc.nextInt();

        System.out.println(" enter the reversing till  t  ");
        int t = sc.nextInt();


        for(int i = n; i>=t ;i--){

            System.out.println(i);
        }





    }


}
