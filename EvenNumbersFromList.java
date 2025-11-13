package StreamQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenNumbersFromList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> abc=Arrays.asList(23,34,45,22,12);
		abc.stream()
		.filter(x->x%2==0)
		.collect(Collectors.toList())
		.forEach(System.out::println);

	}

}
