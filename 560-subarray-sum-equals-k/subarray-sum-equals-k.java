class Solution {
    public int subarraySum(int[] nums, int k) {
        int[] p = new int[nums.length];
        p[0] = nums[0];
        for(int i = 1; i < nums.length; i++){
            p[i] = nums[i] + p[i - 1];
        }

        int count = 0; 
        Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0,1);

        for(int i = 0; i < nums.length; i++){
            int required = p[i] - k;
            if(mp.containsKey(required)){
                count += mp.get(required);
            }

            mp.put(p[i], mp.getOrDefault(p[i], 0) + 1);
        }

        return count;
    }
}