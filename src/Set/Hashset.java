package Set;

import java.util.HashSet;
import java.util.Iterator;

public class Hashset {
	
	public static void main(String[] args) {
		HashSet<Integer> set = new HashSet<Integer>();
		set.add(1);
		set.add(20);
		set.add(15);
		//
		for (Integer s1 : set) {
			System.out.println(s1);	
		}
		
		Iterator<Integer> iterator = set.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
	}
	

}
