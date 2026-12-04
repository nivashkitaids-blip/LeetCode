class Solution {
   /* public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int cursum = 0;
        int count = 0;
        for(int x : nums){
            cursum += x;
            int need = cursum - k;
            if(map.containsKey(need)){
                count = count+map.get(need);
            }
            map.put(cursum,map.getOrDefault(cursum,0)+1);
        }
        return count;
    } */

    public int subarraySum(int[] nums, int k) {
        int count = 0;

        // Pick every possible starting index
        for (int start = 0; start < nums.length; start++) {
            int currentSum = 0;

            // Expand the subarray to every possible ending index
            for (int end = start; end < nums.length; end++) {
                currentSum += nums[end];

                if (currentSum == k) {
                    count++;
                }
            }
        }

        return count;
    }

}