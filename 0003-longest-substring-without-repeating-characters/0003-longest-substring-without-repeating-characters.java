class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0, j = 0;
        Set<Character> set = new HashSet<>();
        int res = 0;
        while(j<s.length()) {
            char c = s.charAt(j);
            while(set.contains(c)) {
                set.remove(s.charAt(i));
                i++;
            }
            set.add(c);
            j++;
            res = Math.max(res, set.size());
        }
        return res;
    }
}