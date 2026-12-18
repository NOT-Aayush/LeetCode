
class Solution {
    public int findShortestSubArray(int[] nums) {

        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Integer> first = new HashMap<>();

        int degree = 0;
        int ans = nums.length;

        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];

            freq.put(num, freq.getOrDefault(num, 0) + 1);

            first.putIfAbsent(num, i);

            if (freq.get(num) > degree) {
                degree = freq.get(num);
                ans = i - first.get(num) + 1;
            }
            else if (freq.get(num) == degree) {
                ans = Math.min(ans, i - first.get(num) + 1);
            }
        }

        return ans;
    }
}
