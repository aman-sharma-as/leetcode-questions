class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int[] p = new int[nums.length];
        int count = 0;
        Map<Integer, Integer> mp = new HashMap<>();

        p[0] = nums[0];
        mp.put(0, 1);

        for(int i = 1; i < nums.length; i++){
            p[i] = nums[i] + p[i - 1];
        }

        for(int i = 0; i < p.length; i++){
            int required = p[i] - goal;

            if(mp.containsKey(required))
                count += mp.get(required);

            mp.put(p[i], mp.getOrDefault(p[i], 0) + 1);
        }

        return count;
    }
}