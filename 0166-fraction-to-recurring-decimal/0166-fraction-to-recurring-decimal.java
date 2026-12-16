class Solution {
    public String fractionToDecimal(int n, int d) {
        if (n==0) return "0";
        StringBuilder sb = new StringBuilder();
        if((n<0) ^ (d<0)){
            sb.append("-");
        }
        long a = Math.abs((long)n);
        long b = Math.abs((long)d);
        sb.append(a/b);
        long rem = a%b;
        if(rem==0){
            return sb.toString();
        }
        sb.append(".");
        HashMap<Long,Integer>map = new HashMap<>();
        while(rem!=0){
            if(map.containsKey(rem)){
                int pos = map.get(rem);
                sb.insert(pos,"(");
                sb.append(")");
                break;
            }
            map.put(rem,sb.length());
            sb.append(rem*10/b);
            rem=rem*10 %b;

        }
        return sb.toString();
        
    }
}