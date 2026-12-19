package svpp;
class Animal1{
	void sound() {
		System.out.println("animal makes sound");
	}
}
class Dog1 extends Animal1{
	@Override
	void sound() {
	System.out.println("Dog barks");
	}
}
class Cat1 extends Animal1{
	@Override
	void sound() {
	System.out.println("Cat meows");
	}
}
public class Runtime {
public static void main(String[] args) {
	Animal1 a1;
	a1=new Dog1();
	a1.sound();
	a1=new Cat1();
	a1.sound();
	
}
}
