package com.Fail_Fast_Fail_Safe;

import java.util.ArrayList;
import java.util.List;

public class Fail_Fast {

	public static void main(String[] args) {
		List<String> l1 = new ArrayList<String>();
		l1.add("AK");
		l1.add("NK");
		for (String s1 : l1) {
			l1.add("KP");
		}

		System.out.println(l1);
	}
}
