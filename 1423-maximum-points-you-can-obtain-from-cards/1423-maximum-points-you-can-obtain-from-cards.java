class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        k=n-k;
        int cursum = 0;
        int arrsum = 0;
        for(int i =0;i<n;i++){
            if(i<k)
                cursum = cursum+cardPoints[i];
            arrsum += cardPoints[i];
        }
       /* int maxsum = cursum;
        for(int i =1;i<=k;i++){
            cursum = cursum+cardPoints[n-i]-cardPoints[k-i];
            maxsum = Math.max(maxsum,cursum);
        } */
        int i =0;
        int j=k-1;
        int maxsum = cursum;
        while(j+1<n){
            cursum = cursum-cardPoints[i]+cardPoints[j+1];
            i++;
            j++;
            maxsum=Math.min(cursum,maxsum);
        }
        return arrsum-maxsum;
         
    }
}