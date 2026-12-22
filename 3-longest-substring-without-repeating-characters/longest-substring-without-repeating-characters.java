class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        HashSet <Character> set = new HashSet<>();
        int ans = 0;
        for(int i = 0; i < s.length(); i++){
            char ch_r = s.charAt(i);
            while(set.contains(ch_r)){
                char ch_l = s.charAt(l);
                set.remove(ch_l);
                l++;
            }
            set.add(ch_r);
            ans = Math.max(ans, i-l+1);
        }
        return ans;
    }
}