package loops.pattern;


import java.sql.SQLOutput;
import java .util.*;
public class HighestFactor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the no ");

        int n = sc.nextInt();


     int hf=1;
     for(int i=1;i<n;i++){
         if(n%i==0){
             hf=i;
             System.out.println(i);
         }

     }
     System.out.println(" highst facotr " + hf);
   fun(n);



        }
        public static void fun ( int n){

        int f=1;
        for (int j=n-1;j>=1;j--){
            if(n%j==0){
                f=j;
                break;
            }
        }
            System.out.println("f " + f);

        }





    }


