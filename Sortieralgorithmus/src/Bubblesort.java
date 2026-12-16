import java.util.ArrayList;

public class Bubblesort {

	public static ArrayList<Integer> bubblesort(ArrayList<Integer> list) {

		for (int i = 0; i < list.size() - 1; i++) {
			for (int j = 0; list.get(i) > list.get(i + 1); j++) {
				int temp = list.get(i + 1);
				list.set(i + 1, list.get(i));
				list.set(i, temp);
				
				bubblesort(list);
			}
		

		}
		return list;
	}
}
