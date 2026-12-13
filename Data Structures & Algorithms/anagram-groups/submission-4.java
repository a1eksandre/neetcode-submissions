class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> grps = new HashMap<>();
        for (String s : strs) {
            grps.computeIfAbsent(key(s), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(grps.values());
    }

    private String key(String s) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        return Arrays.toString(count);
    }
}