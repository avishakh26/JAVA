
interface animal{
    void sound();
}

class dog implements animal{
    public void sound(){
        System.out.println("Dogs can speak too");
    }
}






public class referanceVariable {
    public static void main(String[] args) {
        animal a = new dog();

        a.sound();
        
    }
    
}
