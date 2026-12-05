
class Solution {
    public String mapWordWeights(String[] words, int[] weights) {

        String result = "";

        for(int i = 0; i < words.length; i++)
        {
            int sum = 0;

            for(int j = 0; j < words[i].length(); j++)
            {
                char c = words[i].charAt(j);

                int ind = c - 'a';

                sum += weights[ind];
            }

            int rem = sum % 26;

            char mapped = (char)('a' + (25 - rem));

            result += mapped;
        }

        return result;
    }
}
