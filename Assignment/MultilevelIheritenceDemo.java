class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
        System.out.println("Person Constructor");
    }

    public void displayPerson() {
        System.out.println("Name: " + name);
    }
}

class Employee extends Person {
    protected double salary;

    public Employee(String name, double salary) {
        super(name);
        this.salary = salary;
        System.out.println("Employee Constructor");
    }

    public void displayEmployee() {
        System.out.println("Salary: ₹" + salary);
    }
}

class Manager extends Employee {
    private String department;

    public Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
        System.out.println("Manager Constructor");
    }

    public void displayManager() {
        displayPerson();
        displayEmployee();
        System.out.println("Department: " + department);
    }
}

public class MultilevelInheritanceDemo {
    public static void main(String[] args) {

        Manager m = new Manager("Siri", 80000, "Cyber Security");

        System.out.println("Manager Details");
        m.displayManager();
    }
}