package com.Dipasha;

public class StringImmutable {
	public static void main(String[] args) {
		//not thread safe
		StringBuilder sb = new StringBuilder("Java");
				sb.append("Programming");
		        System.out.println(sb);
		        
	    //Thread safe
		        StringBuffer sb2 = new StringBuffer("Java");
		        sb2.append("Programming");
		        System.out.println(sb2);
		        
	}

}
