class Solution {
    public String decodeMessage(String key, String message) {

        boolean[] visited = new boolean[26];
        char[] map = new char[26];

        int index = 0;
        for (int i = 0; i < key.length(); i++) {

            char ch = key.charAt(i);

            if (ch != ' ' && !visited[ch - 'a']) {

                visited[ch - 'a'] = true;

                map[ch - 'a'] = (char)('a' + index);

                index++;
            }
        }
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < message.length(); i++) {

            char ch = message.charAt(i);

            if (ch == ' ') {
                result.append(' ');
            }
            else {
                result.append(map[ch - 'a']);
            }
        }
        return result.toString();
    }
}
