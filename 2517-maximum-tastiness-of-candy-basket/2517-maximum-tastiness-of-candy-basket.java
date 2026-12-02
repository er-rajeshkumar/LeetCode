class Solution {
    public static boolean isValid(int[] position, int m, int mid){
        int count = 1;
        int dist = 0;
        int prev = position[0];
        for(int i = 0; i < position.length; i++){
            if( position[i] - prev < mid){
                continue;
            }else{
                count ++;
                prev = position[i];
            }
            
        }

        return count >= m;
    }
    public int maximumTastiness(int[] position, int m) {
        int n = position.length;
        if(n < m){
            return 0;
        }
        Arrays.sort(position);
        int  low = 1;
        int high = position[n-1];
        int ans = 0;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(isValid(position, m, mid)){
                ans = mid;
                low = mid+1;

            }else{
                high = mid-1;
            }
        }
        return ans;
    }
}