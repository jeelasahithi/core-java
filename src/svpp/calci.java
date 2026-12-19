package svpp;
interface Calculator1{
	   double	add();
		double sub();
		double mul();
	}
	class Are implements Calculator1{
		double add(double  a,double  b){
			return a+b;
		}
		double sub(double a,double b) {
			return a-b;
		}
		double mul(double a,double b) {
			return a*b;
		}
		@Override
		public double add() {
			return 0;
		}
		@Override
		public double sub() {
			return 0;
		}
		@Override
		public double mul() {
			return 0;
		}
	}
public class calci {
	public static void main(String[] args) {
		Are a=new Are();
		a.add(10,20);
		System.out.println(a.add(90,20));
		System.out.println(a.sub(20,30));
		System.out.println(a.mul(20,30));
	}
}
