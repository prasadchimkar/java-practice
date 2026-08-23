class Staff_member

{

String name;

String department;

Staff_member(String name,String department)

{

this.name=name;

this.department=department;

}

void display_role()

{

System.out.println("name="+name);

System.out.println("department="+department);

} 

}

class Professor extends Staff_member

{

Professor(String name,String department)

{

super(name,department);

}

void display_role()

{

System.out.println("professor:");

System.out.println("name="+name);

System.out.println("department="+department); Admnistrator(String name,String department)

{

super(name,department);

}

void display_role()

{

System.out.println("administrator:");

System.out.println("name="+name);

System.out.println("department="+department);

}

}

class Librarian extends Staff_member

{

Librarian(String name,String departemnt)

{

super(name,departemnt);

}

void display_role()

{

System.out.println("librarian:");

System.out.println("name="+name);

System.out.println("department="+department);

}

}

class Sample_staff

{

public static void main(String[]args)

{

Staff_member S1=new Professor("MR.Prasad","CS");

Staff_member S2=new Admnistrator("MR.Aditya","Admission");

Staff_member S3=new Librarian("MR.Aryan","Library"); S1.display_role();

S2.display_role();

S3.display_role();

}

}

