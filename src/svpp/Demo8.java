package svpp;
interface Jungle{
	void sound();
	void eat();
}
class Lion implements Jungle{
	public void sound() {
		System.out.println("lion roars");
	}
	public void eat() {
		System.out.println("lion roars in forest");
	}
	
}
public class Demo8 {
	public static void main(String[] args) {
		Lion l=new Lion();
		l.sound();
		l.eat();
	}
}
