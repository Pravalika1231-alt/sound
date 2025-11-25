class Animal {
       void sound() {
               System.out.println( "Animal makes sound");
        }
}
class  Dog extends Animal {
          void sound() {
                  System.out. println( "The dog barks");
           }
 }
 public class Inheritance {
           public static void main(String[] args) {
                Dog d = new Dog();
                d.sound();
                d.sound();
             }
 }
