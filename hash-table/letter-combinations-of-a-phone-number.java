class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) return new ArrayList<>();
        HashMap<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        List<String> ans = new ArrayList<>();
        rec(0,ans,digits,map, new StringBuilder());
        return ans;
    }
    static void rec(int curr,List<String> ans,String digits,HashMap<Character,String> map,StringBuilder str){
        if (curr == digits.length()){
            ans.add(str.toString());
            return;
        }
        String letters = map.get(digits.charAt(curr));

        for (int i=0;i<letters.length();i++){
            str.append(letters.charAt(i));
            rec(curr+1,ans,digits,map,str);
            str.deleteCharAt(str.length() - 1);
        }
    }
}