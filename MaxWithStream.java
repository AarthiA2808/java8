package StreamQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;

public class MaxWithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> sumvalue=Arrays.asList(1,2,3,4,5);
		OptionalInt max=sumvalue.stream()
		.mapToInt(Integer::intValue)
		.max();
		System.out.println(max);

	}

}
