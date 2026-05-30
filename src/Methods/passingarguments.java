package Methods;

public class passingarguments {


    public static void fun(String name){

        System.out.println("hello " +
                "" + name);
    }

    public static void select(int x,int y){

        x=x+y;
        y=x-y;
        x=x-y;
        System.out.println(+x + " value of x \n" +y + " value of y ");

    }

    public static void main(String[] args){

        fun("sanjeet");
        select(5,10);
        age("sanjeet",25);
        age("rahul",24);

    }
    public static void age(String name, int age){
        System.out.println("hello my name is " + name );
        System.out.println("my age is "+ age);
    }
}
