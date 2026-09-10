import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		
		List<Integer> list2 = new ArrayList<>();
		list2.add(13);
		list2.add(25);
		
		List<List<Integer>> list3 = new ArrayList<>();
		list3.add(list2);
		list3.add(list);
		
		for(List<Integer> l:list3)
		{
			for(Integer i : l)
			{
				System.out.println(i);
			}
		}
		
		
		
	}
}
