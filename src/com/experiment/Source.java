package com.experiment;

import java.util.ArrayList;

public class Source {
	public ArrayList<String> changeOccurrence(ArrayList<String> a,String m,String n){
		for(int i = 0; i<a.size(); i++) {
			String currentStr = a.get(i);
			if(currentStr.equals(m))
				a.set(i, n);
		}
		return a;
	}
	public String listIndex(ArrayList<String> list) {
		return list.get(0);
	}
	public ArrayList<String> listAfter(ArrayList<String> a, String m, String n){
		ArrayList<String> result = new ArrayList<String>();
		for(String str: a) {
			result.add(str);
			if (str.equals(m)){
				result.add(n);
			}
		}
		return result;
	}
	public static void main(String[] args) {
		Source source = new Source();
		ArrayList<String> list = new ArrayList<>();
		list.add("A");
		list.add("B");
		list.add("S");
		list.add("D");
		list.add("B");
		System.out.println(list);
		System.out.println(source.changeOccurrence(list, "B", "F"));
		System.out.println(source.listIndex(list));
		System.out.println(source.listAfter(list, "F", "Z"));
	}
}
