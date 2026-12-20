class Solution {
    public List<String> restoreIpAddresses(String s) {
        int n = s.length();
        ArrayList<String> arr = new ArrayList<>();
        for(int i=1;i<n&&i<=3;i++){
            for(int j=i+1;j<n&&j<=i+3;j++){
                for(int k=j+1;k<n&&k<=j+3;k++){
                    String a = s.substring(0,i);
                    String b = s.substring(i,j);
                    String c = s.substring(j,k);
                    String d = s.substring(k);
                    if(a.length()<=3 && b.length()<=3 && c.length()<=3 && d.length()<=3 & valid(a) && valid(b) && valid(c) && valid(d)){
                        arr.add(a+"."+b+"."+c+"."+d);
                    }
                }
            }
        }
        return arr;
        
    }
    public boolean valid(String s){
        if(s.length()>1 && s.charAt(0)=='0') return false;
        return Integer.parseInt(s) <= 255;
    }
}