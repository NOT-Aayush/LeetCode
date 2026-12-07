class Solution {
    public int minimumBuckets(String hamsters) {
        int ans=0;
        StringBuilder s = new StringBuilder(hamsters);
        for (int i=0;i<=s.length()-1;i++){
            if(s.charAt(i)=='H'){
                //chk left
                if (i - 1 >= 0 && s.charAt(i - 1) == 'F') {
                    continue;
                }
                //chk right
                if(i+1<s.length() && s.charAt(i+1) == '.'){
                    s.setCharAt(i+1, 'F');
                    ans++;
                }
                //set left
                else if(i-1>=0 && s.charAt(i-1) == '.'){
                    s.setCharAt(i-1, 'F');
                    ans++;
                }
                else return -1;
            }
        }
        return ans;
    }
}