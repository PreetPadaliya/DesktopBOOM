class Emp{
    private int salary;

    public Emp(){
        salary = 100;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
    public int getSalary() {
        return salary;
    }
}
public class ConstExe {
    public static void main(String[] args) {
        Emp e = new Emp();
       // e.setSalary(10000);
        System.out.println(e.getSalary());

    }
}

