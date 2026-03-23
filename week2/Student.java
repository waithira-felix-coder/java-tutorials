package week2;
//An Object is an instance of a class.
//methods are functions defined in a class. They are used to perform operations on objects of that class. Methods can have parameters and return types, and they can be called on objects to execute specific actions or retrieve information. In Java, methods are defined within a class and can be invoked using the object of that class. They play a crucial role in encapsulating behavior and enabling interaction with objects in object-oriented programming.
//This program defines a "Student" class with attributes for name, roll number, and section. It includes a constructor to initialize these attributes and a method to print the student's details. In the main method, three student objects are created with different values, and their details are printed to the console using the "printDetails" method.
//program to illustraye objects, created some students as objects.
//This program defines a "Student" class with attributes for name, roll number, and section. It includes a constructor to initialize these attributes and a method to print the student's details. In the main method, three student objects are created with different values, and their details are printed to the console using the "printDetails" method.
public class Student {
    //Declaring attributes
    String name;
    int rollNo;
    String section;

    //Initializing attributes
    Student(String name, int rollNo, String section){
        this.name = name;
        this.rollNo = rollNo;
        this.section = section;
    }
    //Print details
        public void printDetails(){
            System.out.print("Student Details: ");
            System.out.println(this.name+ ","+ this.rollNo +","+ section);
        }

        public static void main(String[] args){
        //create student objects
            Student student1 = new Student("Robert", 1, "c2");
            Student student2 = new Student("Adam", 2, "c4");
            Student student3 = new Student("June", 3, "c1");

            //print student details
            student1.printDetails();
            student2.printDetails();
            student3.printDetails();
        }
}
