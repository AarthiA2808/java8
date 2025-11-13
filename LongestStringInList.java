package StreamQuestion;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class LongestStringInList {

	public static void main(String[] args) {
		List<String> abc=Arrays.asList("dsasdsaf","nfkajd","hfksdhkdhfds");
		Optional<String> j=abc.stream()
		.max((str1,str2)->str1.length()-str2.length());
		System.out.println(j.isPresent()?j.get():"NA");
		
		//using comparator
		Optional<String> k=abc.stream()
		.collect(Collectors.maxBy(Comparator.comparing(String::length)));
		System.out.println(k.isPresent()?k.get():"NA");

	}

}
