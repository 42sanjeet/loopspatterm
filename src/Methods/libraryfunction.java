package Methods;



import java.util.Scanner;
public class libraryfunction {

    public static void main(String[] args){


        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no ");
        int n = sc.nextInt();

        System.out.println("enter the power ");
        int p = sc.nextInt();
        int result = 1;


        for(int i=1;i<=p;i++){
         result = result*n;

        }
        System.out.println("power total " +result);


      power(n,p);


    }


        public static void power(int b,int e){


double result = Math.pow(b,e);
        System.out.println("result are " + result);



    }
}
