class Monkey2{
    void jump(){
        System.out.println("jumping...");
    }
    void bite(){
        System.out.println("biting...");
    }
}
interface BasicAnimal2{
    void eat();
    void sleep();
}
class Human2 extends Monkey2 implements BasicAnimal2{
    void speak(){
        System.out.println("Speaking...");
    }

    public void eat(){
        System.out.println("Eating");
    }
    public void sleep(){
        System.out.println("Sleeping");
    }
}

public class PS11_5 {
    public static void main(String[] args) {

     Monkey2 m = new Human2();
     m.jump();
     m.bite();
      //m.speak(); --Cannot use speak method because the reference is monkey which does not have speak method

     BasicAnimal2 b = new Human2();
     //b.speak(); --error
       b.eat();
       b.sleep();



    }
}

