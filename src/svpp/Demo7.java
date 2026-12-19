package svpp;
abstract class Bird{
	abstract void sound();
	void eat() {
		System.out.println("Bird is flying");
	}
}
class fly extends Bird{
	@Override
	void sound() {
		System.out.println("fly is flying");
	}
}
class Bee extends Bird{
	@Override
	void sound() {
		System.out.println("bee is singing");
	}
}

public class Demo7 {
public static void main(String[] args) {
	fly f=new fly();
	f.sound();
	f.eat();
	Bee b=new Bee();
	b.sound();
 
}
}
