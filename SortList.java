package StreamQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortList {

	public static void main(String[] args) {
		List<String>sortList=Arrays.asList("bananan","apple","fruit");
		sortList.stream()
		.sorted()
		.collect(Collectors.toList())
		.forEach(System.out::println);
				
	}

}
