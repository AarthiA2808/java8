package StreamQuestion;

import java.util.Arrays;
import java.util.List;

public class CountCharacterInstring {

	public static void main(String[] args) {
		List<String> stringArray=Arrays.asList("bananan","apple","fruit");
		char search='a';
		long countvalue=stringArray.stream()
		.filter(x->x.contains(String.valueOf(search)))
		.count();
		System.out.println(countvalue);
	}

}
