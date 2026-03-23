package week3;

public class Tester2 {
  public static void main(String[] args) {
    Animal a = new Animal(); //Animal reference and object

    //Dynamic binding
    Animal b = new Dog(); // Animal reference but dog object

    a.move();//Runs the method in Animal class

    b.move(); //Runs the method in dog class

  }
}
