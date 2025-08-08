package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveDuplicate {
	public static void main(String[] args) {
		ArrayList<Integer> arr1 = new ArrayList<Integer>(Arrays.asList(10,20,30,40,40,50,50));
		ArrayList<Integer> arr2 = new ArrayList<Integer>();
		for(Integer arr : arr1) {
			if(!arr2.contains(arr)) {
				arr2.add(arr);
			}
		}
		System.out.println(arr2);
		
		
	}

}
