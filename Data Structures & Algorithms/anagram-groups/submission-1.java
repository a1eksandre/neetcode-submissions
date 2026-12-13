class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> grps = new ArrayList<>();
        Map<Integer, Integer> grpNums = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            if (grpNums.containsKey(i)) {
                continue;
            }
            
            grps.add(new ArrayList<String>());
            grps.get(grps.size() - 1).add(strs[i]);
            grpNums.put(i, grps.size() - 1);
            for (int j = i + 1; j < strs.length; j++) {
                if (!grpNums.containsKey(j) && isAnagram(strs[i], strs[j])) {
                    grpNums.put(j, grpNums.get(i));
                    grps.get(grpNums.get(j)).add(strs[j]);
                }
            }
        }

        return grps;
    }

    private boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] seen = new int[26];
        for (int i = 0; i < s.length(); i++) {
            seen[s.charAt(i) - 'a']++;
            seen[t.charAt(i) - 'a']--;
        }
        for (int c : seen) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }
}
