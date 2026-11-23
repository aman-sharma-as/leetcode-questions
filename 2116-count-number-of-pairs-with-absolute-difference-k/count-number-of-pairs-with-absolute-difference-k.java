class Solution {
    public int countKDifference(int[] nums, int k) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int count = 0;

        for(int i = 0; i < nums.length; i++){
            int val1 = nums[i] - k;
            int val2 = k + nums[i];

            if(mp.containsKey(val1)){
                count += mp.get(val1);
            }
            if(mp.containsKey(val2)){
                count += mp.get(val2);
            }

            mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
        }

        return count;
    }
}