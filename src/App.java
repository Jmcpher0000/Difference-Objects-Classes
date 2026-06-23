// Class: A class is a blueprint or template.
// It describes what a Student should have and what a Student can do.
class Student {
    String name;
    int age;
    String major;

    Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }

    void introduce() {
        System.out.println("Hello, my name is " + name + ".");
        System.out.println("I am " + age + " years old.");
        System.out.println("My major is " + major + ".");
        System.out.println();
    }
}

public class App {
    public static void main(String[] args) {

        // Student is the class, which acts like the blueprint.
        // studentOne and studentTwo are objects created from the Student class.

        Student studentOne = new Student("Jeremiah", 39, "Computer Science");
        Student studentTwo = new Student("Michael", 25, "Cybersecurity");

        // Each object has its own data, but both use the same class structure.
        studentOne.introduce();
        studentTwo.introduce();
    }
}