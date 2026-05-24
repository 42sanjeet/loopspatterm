package conditional.statement;


import java.util.Scanner;

public class question {

    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        /******************************************************************************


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
         }*/

/*****************************************************************************
 *
 */
   /******************
        System.out.println(" enter the no ");
        int n = sc.nextInt();

        if(n%2==0){
            System.out.println("even no ");
        }else {
            System.out.println(" odd ");
        }
*/

        System.out.println( " enter the year ");
        int  y  = sc.nextInt();

        if(y%400==0 || (y%4==0 && y%100!=0)){
            System.out.println("is a leap year ");
        }else {
            System.out.println("not a leap year");
        }





    }}
