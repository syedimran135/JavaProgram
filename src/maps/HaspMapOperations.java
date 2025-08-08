package maps;

import java.util.HashMap;
import java.util.Map;

public class HaspMapOperations {
	public static void main(String[] args) {
		
		Driver d1 = new Driver(1, "Imran", 22.56);
		Driver d2 = new Driver(2, "Vineeth", 32.56);
		Driver d3 = new Driver(3, "Vachan", 52.56);
		Driver d4 = new Driver(4, "Sameer", 72.56);
		
		Map<Integer,Driver> drivers = new HashMap<Integer,Driver>();
		drivers.put(d1.id,d1);
		drivers.put(d2.id,d2);
		drivers.put(d3.id,d3);
		drivers.put(d4.id,d4);
		
		for (Integer key : drivers.keySet()) {
			System.out.println(key + " : " + drivers.get(key) );
		}
		
		
		
		
	}
}
	class Driver{
		int id;
		String name;
		double distanceTravelled;
		
		public Driver(int id, String name, double distanceTravelled) {
			super();
			this.id = id;
			this.name = name;
			this.distanceTravelled = distanceTravelled;
		}

		@Override
		public String toString() {
			return "Driver [id=" + id + ", name=" + name + ", distanceTravelled=" + distanceTravelled + "]";
		}
		
		
		
		
		
	}
	

