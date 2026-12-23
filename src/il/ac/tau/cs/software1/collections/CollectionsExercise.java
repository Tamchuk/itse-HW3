package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character, Integer> maxCounts = new HashMap<>();

		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				char c = entry.getKey();
				// We want characters with empty sets to be 0
				maxCounts.putIfAbsent(c, 0);

				for (String s : entry.getValue()) {
					int count = counts.computeIfAbsent(c, k -> new HashMap<>()).merge(s, 1, Integer::sum);

					maxCounts.merge(c, count, Integer::max);
				}
			}
		}

		return maxCounts;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> copy = new ArrayList<>(lst);
		Collections.sort(copy, (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p)));

		return copy;
	}
}
