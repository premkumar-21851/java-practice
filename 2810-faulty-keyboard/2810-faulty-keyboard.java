class Solution {
    public String finalString(String s) {
        String t = "";
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'i') {
                StringBuilder x = new StringBuilder();
                for (int j = t.length() - 1; j >= 0; j--) {
                    x.append(t.charAt(j));
                }
                t = x.toString();
            }
            else t += s.charAt(i);
        }
        return t;
    }
}