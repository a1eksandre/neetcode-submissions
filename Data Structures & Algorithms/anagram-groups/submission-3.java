class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> grps = new HashMap<>();
        for (String s : strs) {
            grps.computeIfAbsent(hash(s), k -> new ArrayList<>()).add(s);
        }
        return grps.values().stream().toList();
    }

    private String hash(String s) {
        if (s.isEmpty()) {
            return "0";
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        String hash = "";
        for (int i = 0; i < count.length; i++) {
            if (count[i] > 0) {
                char c = (char) (i + 'a');
                hash += c + "" + count[i];
            }
        }
        return hash;
    }
}
