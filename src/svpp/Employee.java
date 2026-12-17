package svpp;

public class Employee {
String name;
int age;
String college;
Employee(String name,int age,String college){
	this.name=name;
	this.age=age;
	this.college=college;
	}
void display(){
	System.out.println(name);
	System.out.println(age);
	System.out.println(college);
}
public static void main(String[]args) {
	Employee e=new Employee("Sahithi",20,"Svpp");
	e.display();
	Employee e1=new Employee("Digni Sai",22,"Svpcet");
	e1.display();
}
}
