class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        boolean[] present = new boolean[n*n + 5];
        int repeated = 0;
        int missing = 0;
        for(int[] row: grid){
            for(int i: row){
                if(present[i]){
                    repeated = i;
                }
                present[i] = true;
            }
        }
         // Find missing number
        for (int i = 1; i <= n * n; i++) {
            if (!present[i]) {
                missing = i;
                break;
            }
        }
        int[] result = new int[2];
        result[0] = repeated;
        result[1] = missing;
        return result;
    }
}