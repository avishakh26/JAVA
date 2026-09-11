class ah{
    void sound(){
        System.out.println("Imam gay");
    }
}

class bag extends ah {
    void eater(){
        System.out.println("Ami sure");
    }
}

class table extends bag{}

public class ra{
    public static  void main(String[] args) {
        
        bag b = new bag();

        b.eater();
        b.sound();

    }
}