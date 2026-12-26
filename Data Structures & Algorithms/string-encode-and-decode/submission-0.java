class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int sep = str.indexOf('#', i);
            int len = Integer.parseInt(str.substring(i, sep));
            int start = sep + 1;
            result.add(str.substring(start, start + len));
            i = start + len;
        }
        return result;
    }
}