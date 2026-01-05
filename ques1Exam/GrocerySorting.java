import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class GrocerySorting {

	public List<String> sortByName(Grocery[] products)
	{	
		
		List<String> lists = new ArrayList<>();
		for(int i =0 ; i<products.length ; i++ )
		{
			lists.add(products[i].getName());
		}
		return lists.stream().sorted((a,b)->a.compareTo(b)).collect(Collectors.toList());
	}
	
	public Grocery[] sortByName2(Grocery[] products)
	{
		Arrays.sort(products, Comparator.comparing(Grocery::getName));
		return products;
	}
	
}
