package svpp;
class A{
	void run() {
		System.out.println("running");
	}
}
class B extends A{
	void stop() {
		System.out.println("stopped");
	}
}
public class Inheritance {
public static void main(String[]args) {
	B b=new B();
	b.run();
	b.stop();
}
}
