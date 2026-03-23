package week2;
//Encapsulation = a process of binding the data members(attributes) and methods together.

//In encapsulation, the data members of a class are hidden from other classes and can only be accessed through the methods of their current class. Therefore, it is also known as data hiding. To achieve encapsulation in Java, we declare the variables of a class as private and provide public setter and getter methods to modify and view the variables values.

public class Students {
    //Declaring private attributes
    private String name;
    private int rollNo;
    private String section;

    //Initializing attributes
    Students(String name, int rollNo, String section){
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
        Students student1 = new Students("Robert", 1, "c2");
        Students student2 = new Students("Adam", 2, "c4");
        Students student3 = new Students("June", 3, "c1");

        //print student details
        student1.printDetails();
        student2.printDetails();
        student3.printDetails();
    }
}
//In this case only methods can access the private data.