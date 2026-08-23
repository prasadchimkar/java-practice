Class Employee

{

String name;

double salary;

Employee(String name,double salary )

{

this.name=name;

this.salary=salary;

}

void calculate_salary()

{

System.out.println("name="+name);

System.out.println("salary="+salary);

}

}

class Permanent_employee extends Employee

{

Permanent_employee(String name,double salary)

{

super(name,salary);

}

void calculate_salary()

{

System.out.println("permanent employee:");

System.out.println("name="+name);

System.out.println("total salary="+(salary+5000)); {

Contract_employee(String name,double salary)

{

super(name,salary);

}

void calculate_salary()

{

System.out.println("contract employee:");

System.out.println("name="+name);

System.out.println("total salary="+(salary+3000));

}

}

class Sample_employee

{

public static void main(String[]args)

{

Employee E1=new Permanent_employee("chetan",69000);

Employee E2=new Contract_employee("aditya",30000);

E1.calculate_salary();

E2.calculate_salary();

}

}

