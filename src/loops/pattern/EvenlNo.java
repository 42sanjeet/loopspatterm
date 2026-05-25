package loops.pattern;

import java.util.Scanner;

public class EvenlNo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print(" ENTER THE NO ");
        int n = input.nextInt();


        if(n>=0) {
            for (int i =0;i<=n;i++){
                if(i%2!=0) {
                    if(i%5==0)
                    System.out.println("odd positive :  " + i);
                }
            }
        }else if(n<0){
            for (int i=0;i>=n;i--){
                if(i%2!=0) {
                    if(i%5==0)
                    System.out.println("odd negative :  " + i);
                }
            }
        }


        }



}
