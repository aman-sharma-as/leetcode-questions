class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer, Boolean> present = new HashMap<>();
        HashMap<Integer, Boolean> checked = new HashMap<>();

        for(int i : nums)
            present.put(i, true);

        int maxLength = 0;

        for(int i: nums){
            if(!checked.containsKey(i) && !present.containsKey(i-1)){
                int start = i;
                int currentLength = 0;
                while(present.containsKey(start)){
                    currentLength++;
                    checked.put(start, true);
                    start++;
                }
                maxLength = Math.max(maxLength, currentLength);
            }
        }

        return maxLength;
    }
}