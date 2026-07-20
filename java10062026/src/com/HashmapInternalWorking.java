package com;

import java.util.HashMap;
import java.util.Map;

public class HashmapInternalWorking {

	public static void main(String[] args) {

		// hashmap is a data structure that store key and value pair
		// key -> value

		Map<String, Integer> m1 = new HashMap<String, Integer>();

		m1.put("Banana", 10);

//		Key = "Apple"
//		Value = 10

		m1.get("Banana");

		System.out.println(m1.get("Banana"));// 10
		// ==============================================

// Step 2 
//		Internally, it uses an array of buckets.”
//		Index:   0   1   2   3   4   5   6   7
//       		 []  []  []  []  []  []  []  []
//		👉 Each box is called a bucket
//		👉 Data is stored inside these buckets

//		=============================================================
//				Step 3 - 
//				When we insert a key-value pair using put(), the key generates a hashCode.
//		
		"Apple".hashCode();
		"Banana".hashCode();

//		Step - 4.
//		👉 “Using this hash, an index is calculated using (n-1) & hash”
//		🔍 Explanation:
//
//		Array size = n (example: 16)
//		Index is calculated like:

//index = (n - 1) & hash
//		n = 16
//				n-1 = 15
//
//				hash = 12345
//				index = 15 & 12345 = 9
//		5.
//		👉 “and the data is stored in a bucket.”
		
//		🔍 Explanation:
//
//			Inside that bucket, data is stored as a Node
//
//			✅ Example:
//			Bucket[9] → ("Apple", 10)
		
		
//		6.
//		If multiple keys map to the same bucket, it is called a collision.
//		Explanation:
//
//			Two different keys may give same index
		
		
	}
}
