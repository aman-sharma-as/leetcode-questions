class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int[] p = new int[arr.length];
        p[0] = arr[0];
        int[] result = new int[queries.length];
        
        for(int i = 1; i < arr.length; i++){
            p[i] = p[i-1] ^ arr[i];
        }

        for(int i = 0; i < queries.length; i++){
            int start = queries[i][0];
            int end = queries[i][1];
            int sum = 0;
            if(start == 0){
                sum = p[end];
            }
            else{
                sum = p[end] ^ p[start - 1];
            }
            result[i] = sum;
        }

        return result;
    }
}