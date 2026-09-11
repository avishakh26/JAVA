
class calculator{

    int add (int a, int b){
        return a + b;
    }
    
    int add (int a , int b , int  c){
        return a + b - c ;
    }
    
    int add (int a , int b , int c , int d){
        return a + b + c + d;
    }

}


public class overloadingtest{
    public static void main(String[] args){

        calculator c = new calculator();


        System.out.println(c.add(12,10));
        System.out.println(c.add(2,30,67));
        System.out.println(c.add(24,30,54,56));
    }
}