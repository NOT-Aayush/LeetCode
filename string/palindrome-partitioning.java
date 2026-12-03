
class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        rec(0, ans, new ArrayList<>(), s);
        return ans;
    }
    static void rec(int curr, List<List<String>> ans,List<String> arr, String s) {
        if (curr == s.length()) {
            ans.add(new ArrayList<>(arr));
            return;
        }
        for (int i = curr; i < s.length(); i++) {
            String temp = s.substring(curr, i + 1);
            if (isPalindrome(temp)) {
                arr.add(temp);
                rec(i + 1, ans, arr, s);
                arr.remove(arr.size() - 1);
            }
        }
    }

    static boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--))
                return false;
        }
        return true;
    }
}
