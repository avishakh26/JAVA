// public class s6 {

//     class DemoClass {

//         void show(int a) {
//             System.out.println(1);
//         }

//         void show(int a, int b) {
//             System.out.println(12 +","+ 45);
//         }

//         void show(double a) {
//             System.out.println("12.23432");
//         }
//     }

//     public static void main(String[] args) {

//         s6 obj = new s6();
//         DemoClass d = obj.new DemoClass();

//         System.out.println("Hello GUYS");

//         d.show(10);
//         d.show(12, 45);
//         d.show(12.23432);
//     }
// }








public class s6 {

    class Box {
        double w, h, d;

        // Constructor 1: Three parameters
        Box(double w, double h, double d) {
            this.w = w;
            this.h = h;
            this.d = d;
        }

        // Constructor 2: No parameters
        Box() {
            w = h = d = -1;
        }

        // Constructor 3: One parameter
        Box(double len) {
            w = h = d = len;
        }

        void volume() {
            System.out.println("Volume: " + (w * h * d));
        }
    }

    public static void main(String[] args) {

        s6 obj = new s6();

        Box b1 = obj.new Box(10, 20, 30);
        Box b2 = obj.new Box();
        Box b3 = obj.new Box(10);

        b1.volume();
        b2.volume();
        b3.volume();
    }
}


