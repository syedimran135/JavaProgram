package ArrayList;

import java.util.ArrayList;

public class Array {
	
	public static void main(String[] args) {
		
		ArrayList li = new ArrayList();
		ArrayList a2 = new ArrayList();
		li.add(10);
		li.add(25.0);
		li.add(false);
		li.add("Imran");
		li.add(1,"Imran");
		a2.addAll(li);
		//li.set(1,30);
		//li.remove(3);
		//li.clear();
		System.out.println(a2);
		//System.out.println(li.contains("Imran"));
		//System.out.println(li.indexOf("Imran"));
		//System.out.println(li.lastIndexOf("Imran"));
		//System.out.println(li.isEmpty());
		//System.out.println(li.size());
		//System.out.println(li.get(4));
		 
	}

}
