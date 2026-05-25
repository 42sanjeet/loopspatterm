package loops.pattern;


import java.util.Scanner;

public class loopsquestion {

    public static void main(String [] args){

        Scanner sc =new Scanner(System.in);
        System.out.println("enter the no ");
        int n = sc.nextInt();



  /************************************
   *
   *    int t=0;
        for (int i =1;i<=10;i++){
             t = (n*i);
            System.out.println(t);
        }
        System.out.println(" t " + t);

       ************************************************ */

if(n>=0) {
    for (int i =0;i<=n;i++){
        if(i%2!=0)
            System.out.println("odd positive : - " + i);
    }
}else if(n<0){
    for (int i=0;i>=n;i--){
        if(i%2!=0)
            System.out.println("odd negative : - " + i);
    }
        }



    }
    }