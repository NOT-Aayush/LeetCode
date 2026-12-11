
class Solution {
    public String reverseVowels(String s) {
        int i = 0;
        int j = s.length() - 1;
        Set<Character> set = Set.of('a', 'e', 'i', 'o', 'u','A', 'E', 'I', 'O', 'U'); // the set to compare
        StringBuilder sb = new StringBuilder(s); // answer
        while (i < j) {
            if (!set.contains(sb.charAt(i))) {
                i++;
            }
            else if (!set.contains(sb.charAt(j))) {
                j--;
            }
            else {
                char temp = sb.charAt(i);
                sb.setCharAt(i, sb.charAt(j));
                sb.setCharAt(j, temp);
                i++;
                j--;
            }
        }
        return sb.toString();
    }
}
