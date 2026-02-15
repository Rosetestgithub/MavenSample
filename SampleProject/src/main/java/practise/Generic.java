package practise;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Generic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <Integer> numbers=new ArrayList <Integer>();
		numbers.add(1);
		numbers.add(10);
		numbers.add(30);
		numbers.add(30);
		numbers.add(11);
		System.out.println(numbers);
		
		Set <String> fruits=new HashSet <String>();
		fruits.add("apple");
		fruits.add("orange");
		fruits.add("grape");
		fruits.add("guava");
		fruits.add("pineapple");
		System.out.println(fruits);
		
		System.out.println(numbers.lastIndexOf(30));
		System.out.println(numbers.contains(11));
		
		
	}
	

}
