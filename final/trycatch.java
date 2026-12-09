





public class trycatch {
    public static void main(String[] args) {

        try{
            int a = 10/0;
        }
        catch(Exception e){
            System.out.println("Exceptation Handling");
        }
        finally{
            System.out.println("Finally block exceutated");
        }
        
    }
}
