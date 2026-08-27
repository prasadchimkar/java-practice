class Staff_member {

    String name;
    String department;

    Staff_member(String name, String department) {
        this.name = name;
        this.department = department;
    }

    void display_role() {
        System.out.println("Name = " + name);
        System.out.println("Department = " + department);
    }
}

class Professor extends Staff_member {

    Professor(String name, String department) {
        super(name, department);
    }

    void display_role() {
        System.out.println("Professor:");
        System.out.println("Name = " + name);
        System.out.println("Department = " + department);
    }
}

class Administrator extends Staff_member {

    Administrator(String name, String department) {
        super(name, department);
    }

    void display_role() {
        System.out.println("Administrator:");
        System.out.println("Name = " + name);
        System.out.println("Department = " + department);
    }
}

class Sample_staff {

    public static void main(String[] args) {

        Staff_member S1 = new Staff_member("Rahul", "Computer");

        Staff_member S2 = new Professor("Chetan", "Computer");

        Staff_member S3 = new Administrator("Aditya", "Administration");

        S1.display_role();
        S2.display_role();
        S3.display_role();
    }
}