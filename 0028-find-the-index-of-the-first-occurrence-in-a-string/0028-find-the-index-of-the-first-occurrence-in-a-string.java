class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        int i = 0;
        int j =0;
        while(i<n){
            int k =i;
            while(k<n && j<m && haystack.charAt(k)==needle.charAt(j)){
                k++;
                j++;
            }
            if(j==m){
                return i;
            }if(k==n){
                return -1;
            }
            i++;
            j=0;
        }
        return -1;
      
    }
}