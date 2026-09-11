class Phone {

    void show() {
        System.out.println("I am a phone");
    }
}

class SmartPhone extends Phone {

    void show() {
        
        System.out.println("Hi, I am a smart phone");
    }
}


public class dynamic {

    public static void main(String[] args) {

        Phone p = new SmartPhone();

        p.show();
    }
}