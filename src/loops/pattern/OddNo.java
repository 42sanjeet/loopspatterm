package loops.pattern;

import java.util.Scanner;

public class OddNo {





        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print(" ENTER THE NO ");
            int n = input.nextInt();

            int i;
            for (i=0;i<=n;i++){
                if(i%2!=0){
                    System.out.println(i);
                }


            }


        }



    }






