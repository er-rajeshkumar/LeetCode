class Solution {
    public static boolean isValid(int[] nums, int k, long mid){
        int count = 1;
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            if(sum + nums[i] <= mid){
                sum += nums[i];
            }else{
                count++;
                if(count > k || nums[i] > mid){
                    return false;
                }
                sum = nums[i];
            }
        }
        return true;
    }
    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        if(n < days){
            return -1;
        }
        long low = 0;
        long high = 0;
        for(int i : weights){
            high += i;
            low = Math.max(i, low);
        }
        long ans = -1;
        while(low<= high){
            long mid = low + (high - low)/2;
            if(isValid(weights, days, mid)){
                ans = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return (int)ans;
    }
}