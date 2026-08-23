import java.util.Scanner;

class student{

int rollno;

String name;

int []marks;

Scanner sc=new Scanner(System.in);

student(int rollno,String name,int[] marks)

{

this.rollno=rollno;

this.name=name;

this.marks=marks;

}

void input()

{

System.out.println("enter Rollno:");

rollno=sc.nextInt();

sc.nextLine();

System.out.println("enter name");

name=sc.nextLine();

System.out.println("enter marks");

for(int i=0;i<5;i++)

{

marks[i]=sc.nextInt(); void formatname()

{

name=name.trim();name.toUpperCase();

}

int calculatetotal()

{

int total=0;

for(int i=0;i<5;i++)

{

total=total+marks[i];

}

return total;

}

double calculateaverage()

{

return calculatetotal()/5.0;

}

void display()

{

System.out.println("-----student Academic Report-----");

System.out.println("rollno="+rollno);

System.out.println("name="+name);

System.out.println("marks");

for(int i=0;i<5;i++) {

System.out.println(marks[i]+" ");

}

System.out.println("total="+calculatetotal());

System.out.println("avergae="+calculateaverage());

}

}

public class main

{

public static void main(String[]args)

{

student obj=new student( 0 , " " , new int[5]);

obj.input();

obj.formatname();

obj.display();

}

}


