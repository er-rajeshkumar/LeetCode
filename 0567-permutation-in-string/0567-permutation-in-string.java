class Solution {
    public boolean checkInclusion(String s1, String s2) {
        //if s1 len is greater then s2
        if(s1.length() > s2.length()){
            return false;
        }
        int[] freq = new int[26];
        for(char ch : s1.toCharArray()){
            freq[ch - 'a']++;
        }
        int[] freq2 = new int[26];
        for(int i = 0; i < s1.length(); i++){
            freq2[s2.charAt(i) - 'a']++;
        }
        boolean isEqual = Arrays.equals(freq, freq2); 
        if(isEqual){
            return true;
        }
        for(int i =s1.length(); i < s2.length(); i++){
            char curr = s2.charAt(i);
            char prev = s2.charAt(i - s1.length());
            freq2[curr - 'a']++;
            freq2[prev - 'a']--;
            if(Arrays.equals(freq, freq2)){
                return true;
            }
        }
        return false;
    }
}