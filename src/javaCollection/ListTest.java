package javaCollection;

import java.util.ArrayList;
import java.util.List;

public class ListTest {

	public static void main(String[] args) {
		//List<String> list = new ArrayList<>();  //wrapper class Integer
		
//		list.add("nepal ");
//		list.add("China ");
//		list.add("Korea");
//		System.out.println(list);
//		for(String s : list) {
//			System.out.println(s);
			List<Student> list = new ArrayList<>();
			Student s = new Student();
			s.setName("Jersy");
			s.setAge(5);
			s.setColour("White");
			System.out.println(s.get());
			
			
		}
		
	}

