class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set = new HashSet<>();
        for(String email : emails){
            String[] part = email.split("@");
            String local = part[0];
            String domain = part[1];
            String newlocal = " ";
            for(int i=0;i<local.length();i++){
                Character c = local.charAt(i);
                if(c=='+'){
                    break;
                }else if(c!='.'){
                    newlocal = newlocal+c;
                }

            }
            String e = newlocal+"@"+domain;
            set.add(e);
        }
        return set.size();
        
    }
}