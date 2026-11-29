import java.util.ArrayList;

@SuppressWarnings({"unused", "unchecked", "rawtypes"})
public class Demo2 extends Demo1 {

	@Override
	//@SuppressWarnings("unused")
	public void display() {
		System.out.println("Inside Demo2....");
		
		//@SuppressWarnings("unused")
		int a = 10;
		
		//@SuppressWarnings("unused")
		int b = 20;
	}
	
	//@SuppressWarnings("unchecked")
	void decArray() {
		
		//@SuppressWarnings("rawtypes")
		ArrayList al = new ArrayList();
		
		al.add(10);
		al.add(20);
		al.add(30);
		System.out.println(al);
	}
}
