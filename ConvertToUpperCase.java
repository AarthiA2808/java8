package StreamQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertToUpperCase {

	public static void main(String[] args) {
	
		List<String>convert=Arrays.asList("djsfdsj","fdsbfjshbfjdsh","fddsjhdhsj");
		convert.stream()
		.map(String::toUpperCase)
		.collect(Collectors.toList())
		.forEach(System.out::println);

	}

}
