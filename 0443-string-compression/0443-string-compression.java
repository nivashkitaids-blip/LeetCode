class Solution {
    public int compress(char[] chars) {
        int i=0;
        int write =0;
        while(i<chars.length){
            int j =i+1;
            int count =1;
            while(j<chars.length && chars[i]==chars[j]){
                count++;
                j++;
            }
            chars[write]=chars[i];
            write++;
            
            if(count>1){
                for(char c : Integer.toString(count).toCharArray()){
                    chars[write]=c;
                    write++;
                }
            }
            i=j;

        }
        return write;
        
    }
}