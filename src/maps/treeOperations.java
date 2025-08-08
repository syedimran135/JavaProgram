package maps;

import java.util.HashMap;
import java.util.TreeMap;

public class treeOperations {
	
	public static void main(String[] args) {
		TreeMap<String,Integer> map = new TreeMap<String,Integer>();
		map.put("Social", 67);
		map.put("Science", 78);
		map.put("English",98 );
		map.put("Telugu", 88);
		map.put("Hindi", 98);
		map.remove("Hindi");
		
		System.out.println(map);
	}

}
