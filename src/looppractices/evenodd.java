package looppractices;

public class evenodd {
    public static void main(String[] args){


        for (int i =1;i<=100;i++){
            if(i%2!=0){
                if(i%11==0) continue;
                System.out.println(i);
            }
        }
    }
}
