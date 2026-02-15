package practise;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;



public class NonGeneric {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List color=new LinkedList();
		color.add("red");
		color.add("orange");
		color.add("black");
		color.add("white");
		color.add("green");
		System.out.println(color);
		
		Set evenStr=new HashSet();
		evenStr.add(2);
		evenStr.add("two");
		evenStr.add(6.1f);
		evenStr.add("ten");
		evenStr.add(10.02);
		System.out.println(evenStr);
		
		Set evenStr1=new HashSet();
		evenStr1.add(1);
		evenStr1.add("one");
		evenStr1.add(6.1f);
		evenStr1.add("ten");
		evenStr1.add('c');
		System.out.println(evenStr1);
		
		evenStr.addAll(evenStr1);
		System.out.println(evenStr);
		
		System.out.println(evenStr.containsAll(evenStr1));

		
	}

}
