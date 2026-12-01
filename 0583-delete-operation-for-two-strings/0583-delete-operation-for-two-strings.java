class Solution {
        public static int longest(String s1, String s2, int n,int m,int[][]dp){
           if(n == 0 || m ==0) return 0;
           if(dp[n][m] == -1){
               if(s1.charAt(n-1) == s2.charAt(m-1)){
                   dp[n][m]= 1+longest(s1,s2,n-1,m-1,dp);
                   return dp[n][m];
               }else{
                   int case1 = longest(s1,s2,n,m-1,dp);
                   int case2 = longest(s1,s2,n-1,m,dp);
                   dp[n][m]= Math.max(case1,case2);
                   return dp[n][m];
               }
           }
           return dp[n][m];

       }
    public int minDistance(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int [][] dp = new int[n+1][m+1];
        for(int[] i : dp){
            Arrays.fill(i,-1);
         }
         int lcs = longest(s1,s2,n,m,dp);
         return n+m-2*lcs;
        
    }
}