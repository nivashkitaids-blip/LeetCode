class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        for(int k=0;k<Math.pow(2,n);k++){
            List<Integer> temp = new ArrayList<>();
            for(int i=0;i<n;i++){
                if((k&(1<<i))!=0){
                    temp.add(nums[i]);
                }
            }
            result.add(temp);
        }
        return result;

        
    }
}

