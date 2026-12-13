class Solution {
    public static char shift(int c, int x){
        return (char)(c+x);
    }
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder(s); // this is the answer
        for (int i=0; i<s.length();i++){ //looping to convert
            if (i%2==0) continue;  //skipping alphabets
            char newCh = shift(ans.charAt(i-1),(int)ans.charAt(i)-'0'); //shifting
            ans.setCharAt(i,newCh); //assigning ans
        }
        return ans.toString(); // returning after converting
    }
}