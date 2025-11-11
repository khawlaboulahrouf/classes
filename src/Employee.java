public class Employee {
        String name;
        double salary;

        public Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public double annualSalary() {
            return salary * 12;
        }

        public void display() {
            System.out.println("Employee Name: " + name);
            System.out.println("Monthly Salary: " + salary + " DH");
            System.out.println("Annual Salary: " + annualSalary() + " DH");
        }

        public static void main(String[] args) {
            Employee emp1 = new Employee("Khalid", 5000);
            emp1.display();
        }
}
