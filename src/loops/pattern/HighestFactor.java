package loops.pattern;


import java .util.*;
public class HighestFactor {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the no ");

        int n = sc.nextInt();

        int i;

        for(i=1;i<=n;i++) {
            if(n%i==0){
                System.out.println(i);
            }


        }

        }





    }


