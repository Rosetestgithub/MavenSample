package practise;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <Integer> numbers=new ArrayList <Integer>();
		numbers.add(1);
		numbers.add(10);
		numbers.add(30);
		numbers.add(30);
		numbers.add(11);
		System.out.println(numbers);
		
		Iterator<Integer> num=numbers.iterator();
		while(num.hasNext()) {
			System.out.println(num.next());
		}
		num.remove();
		System.out.println(numbers);
		
		for(Integer n:numbers) {
			System.out.println(n);
		}
	}

}
