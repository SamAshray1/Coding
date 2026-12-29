/*Java requires every public top-level class or interface to be saved in its own .java file with the exact same name.
Abstract class vs interface?
Abstract class	| Interface
Can have instance variables	| 	Fields are implicitly public static final
Can have constructors	| 	Cannot have constructors
Can have abstract and concrete methods	| 	Can have abstract, default and static methods
Class can extend one class	| 	Class can implement multiple interfaces
 */
interface Payment {
    void pay(double amount);
}

class CreditCardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using credit card");
    }
} 

public class Abstraction {
    public static void main(String[] args) {
        Payment payment = new CreditCardPayment();
        payment.pay(100.0);
    }
}
