import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class MyLists{
	private MyLists() {}//インスタンス化させない
	
	@SafeVarargs
	public static <E> List<E> of(E...elements){
		return new ArrayList<>(Arrays.asList(elements));
	}
	
	
}