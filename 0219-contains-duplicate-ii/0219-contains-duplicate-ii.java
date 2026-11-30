class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> hs = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            // If nums[i] is already in the set, a duplicate within distance k exists
            if (!hs.add(nums[i])) {
                return true;
            }

            // Remove the element at index (i - k) so future steps only check distance <= k
            if (i >= k) {
                hs.remove(nums[i - k]);
            }
        }

        return false;
    }
}