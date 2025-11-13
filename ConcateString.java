package StreamQuestion;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConcateString {

	public static void main(String[] args) {
		List<String> concatString=Arrays.asList("bananan","apple","fruit");
		String a=concatString.stream()
		.collect(Collectors.joining());
		System.out.println(a);
	}

}
