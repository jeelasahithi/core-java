package svpp;
class Animal{
	void run() {
		System.out.println("running");
	}
	
}
class Dog extends Animal{
	void eat() {
System.out.println("eating");
	}
}
class Cat extends Animal{
	void sleep() {
		System.out.println("sleeping");
	}
}
public class Hierarchical {
	public static void main(String[]args) {
		Dog d=new Dog();
		d.run();
		d.eat();
		Cat c=new Cat();
		c.sleep();
	}
}
