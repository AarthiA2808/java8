package StreamQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class SecondLargestNumber {

	public static void main(String[] args) {
		List<Integer>num=Arrays.asList(12,34,56,78,90);
		OptionalInt a=num.stream()
				.sorted((num1,num2)->num1-num2)
		.mapToInt(Integer::intValue)
		.skip(1).findFirst();

	}

}
