class Animal{
    public void Domestic(){
        System.out.println("From Animal");
    }
}
class Dog extends Animal{
    public void bark(){
        System.out.println("barking");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Dog a = new Dog();
        a.bark();
        a.Domestic();


    }
}
