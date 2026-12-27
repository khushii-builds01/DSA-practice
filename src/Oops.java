// ex-1
//class Pen{
//    String color;
//    String type;  // ballpoint or gel
//
//    public void write(){
//        System.out.println("writing something");
//    }
//    public void printColor(){
//        System.out.println(this.color);
//    }
//}
//
//public class Oops {
//    static void main(String args[]){
//        Pen pen1= new Pen();
//        pen1.color="red";
//        pen1.type="gel";
//
//        Pen pen2= new Pen();
//        pen2.color="green";
//        pen2.type="gel";
//
//        pen1.printColor();
//        pen2.printColor();
//
//    }
//}

// ex-2
//class Student {
//    String name;
//    int age;
//
//    public void printInfo(){
//        System.out.println(this.name);
//        System.out.println(this.age);
//    }
//    //non parametraised constructor
//    Student(){
//        System.out.println(" constructor called");
//    }
//}
//public class Oops{
//    public static void main(String[] args) {
//        Student s1= new Student();
//        s1.name="Khushi";
//        s1.age=19;
//        s1.printInfo();
//    }
//
//}

// single-level Inheritance
//    class Shape {
//    public void area() {
//    System.out.println("displayes area");
//    }
//    }
//    class Triagle extends Shape{
//    public void area(int l, int h){
//        System.out.println(1.0/2*l*h);
//    }
//    }
//    public class Oops {
//    static void main() {
//    Triagle T1 = new Triagle();
//    T1.area(20, 30);
//
//    }
//    }

    // multiple-inheritance
//    class Shape {
//        public void area() {
//            System.out.println("displayes area");
//        }
//    }
//    class Triagle extends Shape {
//        public void area(int l, int h) {
//            System.out.println(1.0 / 2 * l * h);
//        }
//    }
//    class EquilateralTriangle extends Triagle{
//        public void area(int l, int h){
//            System.out.println(1.0/2*l*h);
//        }
//    }
//
//    public class Oops {
//    static void main() {
//        Triagle T1 = new Triagle();
//        T1.area(20, 30);
//
//    }
//   }


   // hierarichal-inheritance
   class Shape {
       public void area() {
           System.out.println("displayes area");
       }
   }
   class Triagle extends Shape {
    public void area(int l, int h) {
        System.out.println(1.0 / 2 * l * h);
    }
  }
   class Circle extends Shape {
    public void area(int r) {
        System.out.println(3.14*r*r);
    }
   }
    public class Oops {
        static void main() {

        }
     }



