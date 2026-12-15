class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> ans = new HashSet<>();
        for(String s : emails){
            String[] a = s.split("@");
            String local = a[0];
            String domain = a[1];
            String newlocal = " ";
            for(int i=0;i<local.length();i++){
                
                if(local.charAt(i)=='+'){
                    break;
                }
                else if(local.charAt(i) != '.'){
                    newlocal = newlocal+s.charAt(i);
                }
            }
            String or = newlocal+"@"+domain;
            ans.add(or);
        }
        return ans.size();

        
    }
}