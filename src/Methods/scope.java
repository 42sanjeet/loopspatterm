package Methods;

public class scope {

    static int i ;
    public static void main(String[] args){
      i=10;
        System.out.println("sta " + i);
        i=20;
        System.out.println("sta " + i);

         int i=50;
        System.out.println("local " +i);
        fun();
        System.out.println("local" +i);

    }
    public static void fun(){
   i=10;
        System.out.println("sta " +i);

       int i =30;
        System.out.println(i);

        int a ,b,c;
        a=1;
        b=2;
        c=a+b;
        System.out.println(c);
        System.out.println(i);
    }
}
