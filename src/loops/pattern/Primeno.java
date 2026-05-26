package loops.pattern;



import java.util.*;
public class Primeno {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the no ");
        int n = sc.nextInt();


        boolean flag =  false ;// prime no

        for(int i=2;i<n;i++){
            if(n%i==0){
                flag =  true;// composite no

                break;
            }

            }

        if(n==1){
            System.out.println("no prime no composite ");
        }
        else if(flag==false){
            System.out.println(" prime no ;" + n);

        }else{
            System.out.println( " composite no ; " + n);
        }







    }
}
