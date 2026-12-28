/*Java requires every public top-level class or interface to be saved in its own .java file with the exact same name. */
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
