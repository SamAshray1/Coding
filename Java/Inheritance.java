// Does Java support multiple inheritance?
// - Multiple inheritance through classes: No.
// - Multiple inheritance through interfaces: Yes.

class Developer extends Employee{
    void code(){
        System.out.println("Coding");
    }
}

public class Inheritance{
    public static void main(String[] args){
        Developer dev = new Developer();
        // dev.work(); // Inherited method from Employee class
        dev.code(); // Method from Developer class
        System.out.println(dev.setSalary(50000));
        System.out.println("Employee Salary: " + dev.getSalary());
    }
}

/*
interface Coder {
    void writeCode();
}

interface Reviewer {
    void reviewCode();
}

// VALID IN JAVA - Implementing multiple interfaces
class Developer extends Employee implements Coder, Reviewer {
    public void writeCode() {
        System.out.println("Writing code");
    }

    public void reviewCode() {
        System.out.println("Reviewing code");
    }
}

*/