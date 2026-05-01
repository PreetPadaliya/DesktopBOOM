abstract class Parent {
    public Parent(){
        System.out.println("I am Constructor of Parent");
    }
    public void sayHello(){
        System.out.println("Hello");
    }
    abstract public void greet();
    abstract public void greet2();
}
class Child extends Parent{
    @Override
    public void greet(){
        System.out.println("Good Morning !");
    }
    @Override
    public void greet2() {
        System.out.println("Good Afternoon !");
    }
}
abstract class Child2 extends Parent{
    public void nothing() {
        System.out.println("I am Good ");
    }
}
public class abstr {
    Child c = new Child();
    // Parent p = new Parent() -- Error
    // Child2 ch = new Child2() -- Error
    Parent p = new Child();
}


