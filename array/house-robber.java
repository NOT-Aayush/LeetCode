class Solution {
    public int rob(int[] nums) {
        int[] dArr = new int[nums.length];
        Arrays.fill(dArr,-1);
        return rec(0,nums,dArr);
    }
    static int rec(int pos,int[] nums,int[] dArr){
        if(pos >= nums.length) return 0;
        if (dArr[pos] != -1) return dArr[pos];
        // take
        int take = nums[pos]+rec(pos+2,nums,dArr);

        // don't take
        int ntake= rec(pos+1,nums,dArr);

        dArr[pos] = Math.max(take, ntake);
        return dArr[pos];
    }
}