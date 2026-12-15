class Solution {
    public Boolean f(int i,String s,HashSet<String> set,int n,Boolean[] dp){
        if(i==n){
            return true;
        }
        if(dp[i]!=null){
            return dp[i];
        }
        for(int j=i+1;j<=n;j++){
            String word = s.substring(i,j);
            if(set.contains(word)){
               if(f(j,s,set,n,dp)){
                   return dp[i]=true;
               }
            }
        }
        return dp[i] = false;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String> set = new HashSet<>(wordDict);
        Boolean[] dp = new Boolean[s.length()];
        int n = s.length();
        return f(0,s,set,n,dp);
        
    }

}