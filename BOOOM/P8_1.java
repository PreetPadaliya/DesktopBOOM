
    class Employee{
        int salary;
        String name;

        public int getSalary() {
            return salary;
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }

    public class P8_1 {
    public static void main(String[] args) {
        Employee preet = new Employee();
       preet.setName("Preet");
        System.out.println(preet.getName());
        preet.salary=50000;
        System.out.println(preet.getSalary());

    }
}
