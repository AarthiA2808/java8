package StreamQuestion;

import java.util.Arrays;
import java.util.List;

public class AverageInList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> avg=Arrays.asList(1,3,4,5,6);
		avg.stream()
		.mapToDouble(Integer::doubleValue)
		.average();

	}

}
