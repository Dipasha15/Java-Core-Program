package com.Dipasha;

import java.util.HashMap;

public class HashMapDemo {
	public static void main(String[] args) {
		HashMap<Integer, String> namesHashMap = new HashMap<Integer, String>();
		namesHashMap.put(101, "Pari");
		namesHashMap.put(102, "Mera");
		namesHashMap.put(103, "Tina");
		namesHashMap.put(103, "Kavya");
		System.out.println(namesHashMap);
	}

}
