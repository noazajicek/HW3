package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> innerMap = new HashMap<>();
		// Iterate through each map in the list
		for (Map<Character, Set<String>> map : mapsList) {
			// Iterate through each entry in the map
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Set<String> valueSet = entry.getValue();
				// If the character is not already in the inner map, add it with an empty inner map
				if (!innerMap.containsKey(key)) {
					innerMap.put(key, new HashMap<>());
				}

				Map<String, Integer> stringCountMap = innerMap.get(key);

				// Iterate through each string in the set and update the count in the inner map
				for (String value : valueSet) {
					// Increment the count for the string in the inner map if it exists, otherwise initialize it to 1
					stringCountMap.put(value, stringCountMap.getOrDefault(value, 0) + 1);
				}
			}
		}
		// Create the final result map
		Map<Character, Integer> resultMap = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : innerMap.entrySet()) {
			Character key = entry.getKey();
			Map<String, Integer> stringCountMap = entry.getValue();
			// Find the maximum count for the character
			int maxCount = 0;
			for (Integer count : stringCountMap.values()) {	
				if (count > maxCount) {
					maxCount = count;
				}
			}
			resultMap.put(key, maxCount);
		}
		return resultMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> wierdComparator = (a,b) -> Double.compare(Math.cos(a%p), Math.cos(b%p));
		List<Integer> copyLst = new ArrayList<>(lst);
		Collections.sort(copyLst, wierdComparator);
		return copyLst;
	}
}
