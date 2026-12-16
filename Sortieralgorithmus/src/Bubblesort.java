import java.util.ArrayList;

public class Bubblesort {
	
	
	public static ArrayList<Integer> bubblesort(ArrayList<Integer> list) {
		
		for (int i = 0; i < list.size(); i++) {
			
			if (list.get(i) > list.get(i + 1)) {
				int temp = list.get(i + 1);
				list.set(i + 1, list.get(i));
				list.set(i, temp);
			} else {
				return Bubblesort.bubblesort(list);
			}
		}
		
		return list;
	}
}
