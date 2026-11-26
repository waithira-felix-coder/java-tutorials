package week6;

public class Student {
  String name;
  int regNo;
  String course;

  //Parameterized constructors
  Student(String name, int regNO, String course) {
    this.name;
    this.regNo;
    this.course;
  }

  void printDetails(){
    System.out.println("Name:  "+ name +",RegNo: " + regNo+ ",Course: "+course)
  }
}

public class Main {
  public static void Main(String[] args) {
    Student s1 = new Student("Patricia", 120, "BUST-121")
    Student s2 = new Student("Felix",121, "Java")
  }
}

