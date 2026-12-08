


interface virat{
    void run();
}
interface gill extends virat{
    void six();

}

class india implements gill{
    @Override 
    public void run(){
        int a = 10 , b = 20 , c;
        c = a + b;
        System.out.println("Virat's run"+c);
    }

    @Override
    public void six(){
        System.out.println("Subman hit only six");
    }

}



public class ExpendingInterface {
    public static void main(String[] args) {
        
        india i = new india();

        i.run();
        i.six();
    }
    
}
