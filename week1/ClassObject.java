//Program to demonstrate Class vs Object

public class ClassObject {
  String name;
  int age;

  void display() {
    System.out.println(name + " " + age);
  }
}

/public class Main {
  public static void main(String args[]) {
    ClassObject s1 = new ClassObject();
   
    s1.name = "Felix";
    s1.age = 21;

    s1.display();
  }
}
