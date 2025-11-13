class Solution {
    public int maxOperations(String s) {
        int res = 0;
        int ones = 0;
        for(int i  = 0; i < s.length(); i++) {
            if(s.charAt(i) == '0' && i > 0 && s.charAt(i - 1) == '0'){
                continue;
            }
            if(s.charAt(i) == '0'){
                res += ones;
            }else {
                ones++;
            }
        }
        return res;
    }
}