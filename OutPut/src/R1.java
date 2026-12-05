import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class R1 {
	public static void main(String[] args) {
		List<Integer> numbers = new ArrayList<>(List.of(30,10,20));
		
		
		Comparator<Integer> comparator = Comparator.reverseOrder();
		Collections.sort(numbers , comparator);
		System.out.println(numbers);
		
		
		
		
		
	}
}
