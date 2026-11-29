class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        boolean[] isPresent= new boolean[n + 2];
        for(int i : nums){
            if(isPresent[i] ){
                list.add(i);
            }else{
                isPresent[i] = true;
            }
        }
        return list;
        //19ms and 70MB 
        // Set<Integer> set = new HashSet<>();
        // for(int i : nums){
        //     if(!set.add(i)){
        //         list.add(i);
        //     }
        // }
        // return list;
    }
}