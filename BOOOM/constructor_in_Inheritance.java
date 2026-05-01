class Base{
        Base(){
            System.out.println("I am a Constructor");
        }
        Base(int x){
            System.out.println("I am an overloaded constructor with value of x as : "+x);
        }
}
class Derived extends Base{
        Derived(){
            System.out.println("I am a Derived class Constructor");
        }
        Derived(int x , int y){
            super(x);
            System.out.println("I am an overloaded constructor of Derived with value of y as : "+y);
        }
}
class childDerived extends Derived{
    childDerived(){
        System.out.println("I am a childDerived class constructor");
    }
    childDerived(int x , int y , int z){
        super(x,y);
        System.out.println("I am an overloaded constructor of childDerived with value of z as : "+z);
    }
}
public class constructor_in_Inheritance {
    public static void main(String[] args) {
        /*Base b = new Base();*/
       /* Derived d = new Derived();*/
        childDerived c = new childDerived(7,17,18);

    }
}
