class Calculator{
    public int add(int a, int b){
        return a+b;
    }

    public double add(double a, double b){
        return a+b;
    }
}

class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

/*
Why does the Dog method execute when the reference type is Animal?
Because Java uses runtime dynamic method dispatch to select the overridden instance method based on the actual object type.
 */
public class Polymorphism {
    public static void main(String[] args){
        Calculator calc = new Calculator();
        System.out.println(calc.add(1, 5));
        System.out.println(calc.add(1.4,5.6));

        Animal a = new Dog();
        a.sound(); // Bark
    }
}
