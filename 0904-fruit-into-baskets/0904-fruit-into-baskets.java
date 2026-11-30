import java.util.HashMap;

class Solution {
    public int totalFruit(int[] fruits) {
        int maxLen = 0;
        int left = 0;
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for (int right = 0; right < fruits.length; right++) {
            int rightFruit = fruits[right];
            freqMap.put(rightFruit, freqMap.getOrDefault(rightFruit, 0) + 1);

            
            while (freqMap.size() > 2) {
                int leftFruit = fruits[left];
                freqMap.put(leftFruit, freqMap.get(leftFruit) - 1);

                if (freqMap.get(leftFruit) == 0) {
                    freqMap.remove(leftFruit);
                }
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}