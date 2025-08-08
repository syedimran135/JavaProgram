package maps;

import java.util.HashMap;

public class MapOperations {
	public static void main(String[] args) {
		
		HashMap<String,Integer> map = new HashMap<String,Integer>();
		map.put("Social", 67);
		map.put("Science", 78);
		map.put("English",98 );
		map.put(null, null);
		
		System.out.println(map);
		
	}

}
