package svpp;
import java.util.*;
public class Hmap {
public static void main(String[] args){
Map<Integer,String> s=new HashMap<>();
s.put(101,"Sahithi");
s.put(102,"Digni Sai");
s.put(103,"priya");
System. out.println(s.get(101));
System. out.println(s.containsKey(102));
System. out.println(s.containsValue("priya"));
System. out.println(s.size());
s.remove("103");
System.out.println(s);
	}
}
