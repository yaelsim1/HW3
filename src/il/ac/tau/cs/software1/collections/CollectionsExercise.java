package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Set<String> value = entry.getValue();
				if (!result.containsKey(key)) {
					result.put(key, 0);
				}
				if (!counts.containsKey(key)) {
					counts.put(key, new HashMap<>());
				}
				
				Map<String, Integer> stringCountMap = counts.get(key);
				for (String str : value) {
					int newCount = 1;
					if (stringCountMap.containsKey(str)) {
						newCount = stringCountMap.get(str) + 1;
					}
					stringCountMap.put(str, newCount);
					if (newCount > result.get(key)) {
						result.put(key, newCount);
					}
				}
			}
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> sortedList = new ArrayList<>(lst);
		Collections.sort(sortedList, new WeirdComparator(p));
		return sortedList;
	}


	private static class WeirdComparator implements Comparator<Integer> {
		private int p;

		public WeirdComparator(int p) {
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b) {
			double cosA = Math.cos(a % p);
			double cosB = Math.cos(b % p);
			if (cosA < cosB) {
				return -1;
			}
			else if (cosA > cosB) {
				return 1;
			}
			else {
				return 0;
			}
		}
	}
}
