class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            counts.merge(s.charAt(i), 1, Integer::sum);
            counts.merge(t.charAt(i), -1, Integer::sum);
        }
        for (int c : counts.values()) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }
}