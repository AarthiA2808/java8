package StreamQuestion;

import java.util.Arrays;
import java.util.List;

public class SumWithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> sumvalue=Arrays.asList(1,2,3,4,5);
		int sum=sumvalue.stream()
		.mapToInt(Integer::intValue)
		.sum();
		System.out.println(sum);

	}

}
