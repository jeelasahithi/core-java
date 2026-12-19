package svpp;
import java.util.*;
public class Arrlist {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>() ;
		s.add ("chandan");
		s.add("archana") ;
		s.add ("priya");
		s.add ("rohit");
		System. out.println("students" +s) ;
		System. out.println(s.get(0)) ;
		s.set (1,"kiran");
		System. out. println(" students"+s) ;
		s.remove("priya");
		System. out. println("student"+s) ;
		System. out.println("size"+s.size());
		System. out.println("is chandan present"+s.contains ("chandan"));
		}
}