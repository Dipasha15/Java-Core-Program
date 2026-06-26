package com.Dipasha;

import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
	public static void main(String[] args) {
		LinkedHashMap<Integer, String> namesHashMap = new LinkedHashMap<Integer, String>();
		namesHashMap.put(101, "Pari");
		namesHashMap.put(102, "Mera");
		namesHashMap.put(103, "Tina");
		namesHashMap.put(103, "Kavya");
		System.out.println(namesHashMap);
	}

}
		

