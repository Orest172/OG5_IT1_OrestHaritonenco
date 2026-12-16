import java.util.ArrayList;

public class SortierTest {
	
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(4); list.add(0); list.add(7); list.add(1); list.add(2); list.add(5); list.add(3); list.add(6);
		
		Bubblesort.bubblesort(list);
		
		System.out.println(list.toString());
	}
}
