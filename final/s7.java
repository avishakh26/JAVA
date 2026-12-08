public class s7 {

    public interface aroplane{
        void flee();
    }

    public interface bird{
        void hunt();

    }

    public class people implements aroplane{
        @Override 
        public void flee(){
            System.out.println("Man can fly");
        }

    }

    public class fish implements bird {
        @Override 
        public void hunt(){
            System.out.println("Birds are hunting");
        }

    }

    public static void main(String[] args){
        
        s7 obj = new s7();

        people a = obj.new people();
        a.flee();

        fish b = obj.new fish();
        b.hunt();
    }
}
