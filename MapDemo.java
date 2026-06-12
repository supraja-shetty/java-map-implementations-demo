import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.TreeMap;

public class MapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		hm.put(1, "Arun");
		hm.put(2, "Ankith");
		hm.put(3, "Karna");
		hm.put(4,"kir");
		hm.put(5, "anjali");
		
		System.out.println("Full Map :" +hm);
		
		System.out.println("Get the specific key: "+hm.get(3));
		
		Set<Integer> keySet = hm.keySet();
		System.out.print("All the key values:");
		for(Integer key: keySet) {
			System.out.println(key);
		}
		
		Collection<String> values = hm.values();
		System.out.print("all the values: ");
		for(String value:values) {
			System.out.println(value);
		}
		
		System.out.print("names Starts with 3 :");
		for(String name: values) {
			if(name.length()==3) {
				System.out.println(name);
			}
		}
		
		System.out.println("Size of the map:"+hm.size());
		System.out.println("Contains key: "+hm.containsKey(5));
		System.out.println("Contains value: "+hm.containsValue("Karna"));
		System.out.println("Is empty: "+hm.isEmpty());
		hm.remove(2);
		System.out.println("after removes id 2: "+hm);
		
		
		System.out.print("Linked Hash Map:");
		LinkedHashMap<Integer,String> lm = new LinkedHashMap<Integer,String>();
		lm.put(1, "Arun");
		lm.put(2, "Ankith");
		lm.put(3, "Karna");
		lm.put(4,"kir");
		lm.put(5, "anjali");
		
		System.out.println("Full Map :" +lm);
		
		
		System.out.print("Tree Map:");
		TreeMap<Integer,String> tm = new TreeMap<Integer,String>();
		tm.put(1, "Arun");
		tm.put(2, "Ankith");
		tm.put(3, "Karna");
		tm.put(4,"kir");
		tm.put(5, "anjali");
		
		System.out.println("Full Map :" +tm);
		
		

		
		
		

	}

}
