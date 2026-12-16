class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s).append((char) 257);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        char c = (char) 257;
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == c) {
                res.add(sb.toString());
                sb.setLength(0);
                continue;
            }
            sb.append(str.charAt(i));
        }
        return res;
    }
}
