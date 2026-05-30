package Methods;

public class swap {

    public static void main(String[] args){
         int a= 5;
         int b = 10;
        System.out.println("a is " +a);
        System.out.println("B is " +b);
        fun(a,b);// a,b are arguments
    }
    public static void fun(int x,int y){// x , y are parameters


       x = x + y;
       y = x - y;
       x = x - y;

       System.out.println("swap x " + x);
      System.out.println("swap y " + y);
    }
}
