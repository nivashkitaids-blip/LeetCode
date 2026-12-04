class Solution {
    
    public int maxSubArray(int[] nums) {
        int currsum =0;
        int maxsum = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            currsum = currsum+nums[i];
            maxsum = Math.max(currsum,maxsum);
            if(currsum<0){
                currsum=0;
            }
          
        }
        return maxsum;
    }

  /*  public int maxSubArray(int[] nums) {
        long maxEndingHere = nums[0];
        long maxSoFar = nums[0];
        for(int i = 1; i<nums.length;i++){
            maxEndingHere = Math.max(nums[i], nums[i]+maxEndingHere);
            maxSoFar = Math.max(maxEndingHere,maxSoFar);
        }
        return (int) maxSoFar;
    } */
}