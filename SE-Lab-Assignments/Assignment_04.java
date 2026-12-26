/* Create a superclass Employee with properties such as name and salary. Derive two subclasses PermanentEmployee and ContractEmployee that override the method calculateSalary(). Demonstrate polymorphism by calculating salaries for different employee types. */

class Employee {

    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void calculate_salary() {
        System.out.println("Name = " + name);
        System.out.println("Salary = " + salary);
    }
}

class Permanent_employee extends Employee {

    Permanent_employee(String name, double salary) {
        super(name, salary);
    }

    void calculate_salary() {
        System.out.println("Permanent Employee:");
        System.out.println("Name = " + name);
        System.out.println("Total Salary = " + (salary + 5000));
    }
}

class Contract_employee extends Employee {

    Contract_employee(String name, double salary) {
        super(name, salary);
    }

    void calculate_salary() {
        System.out.println("Contract Employee:");
        System.out.println("Name = " + name);
        System.out.println("Total Salary = " + (salary + 3000));
    }
}

class Sample_employee {

    public static void main(String[] args) {

        Employee E1 = new Permanent_employee("Chetan", 69000);
        Employee E2 = new Contract_employee("Aditya", 30000);

        E1.calculate_salary();
        E2.calculate_salary();
    }
}