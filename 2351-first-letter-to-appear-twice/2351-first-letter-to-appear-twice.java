class Solution {
    public char repeatedCharacter(String s) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            int a = s.charAt(i) - 'a';

            if (freq[a] == 1) {
                return s.charAt(i);
            }

            freq[a]++;
        }

        return ' ';
    }
}