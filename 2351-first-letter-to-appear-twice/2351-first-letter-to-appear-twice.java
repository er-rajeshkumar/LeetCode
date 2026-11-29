class Solution {
    public char repeatedCharacter(String s) {
        boolean[] chars = new boolean[26];

        for(char ch : s.toCharArray()){
            int idx = ch - 'a';
            if(chars[idx]){
                return ch;
            }else{
                chars[idx] = true;
            }
        }
        return 'a';
    }
}