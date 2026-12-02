class Solution {

    static Map<Integer,Integer> map = new HashMap<>();
    static int steps(int n){
        if(n == 1){
            return 1;
        }
        if(n == 2){
            return 2;
        }
        if(n == 3){
            return 3;
        }
        int curr;
        if(map.containsKey(n)){
            return map.get(n);
        }else{
            curr =  steps(n-1) + steps(n-2);
            map.put(n, curr);
        }
        return curr;
    }
    public int climbStairs(int n) {
        return steps(n);
    }
}