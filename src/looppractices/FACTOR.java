package looppractices;

import java.util.Scanner;

public class FACTOR {

    public static void main(String[] args ){


        Scanner sc =  new Scanner(System.in );
        System.out.println(" enter the no  ");

        int n = sc.nextInt();


        int hf =1;
        int i ;
        for (i = 1;i<=n-1;i++){
            if(n%i==0){


                hf=i;

            }
        }System.out.println("highest factor is "  + hf);





    }
}
