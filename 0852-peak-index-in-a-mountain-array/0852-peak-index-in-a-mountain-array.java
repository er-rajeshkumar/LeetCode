class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int left = 0; 
        int right = arr.length;
        int mid = left + (right - left)/2;

        while(left < right){
            int curr = arr[mid];
            if(arr[mid] > arr[mid-1]  &&  arr[mid] > arr[mid+1]){
                return mid;
            }else if(arr[mid - 1] < arr[mid] ){
                left = mid;
            }else{
                right = mid;
            }
            mid = left + (right - left)/2;
        }

        return 1;
    }
}