class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {

        String[] result = text.split(" ");
        int count = 0;

        for(int i = 0; i < result.length; i++)
        {
            boolean flag = true;

            for(int j = 0; j < brokenLetters.length(); j++)
            {
                if(result[i].contains(String.valueOf(brokenLetters.charAt(j))))
                {
                    flag = false;
                    break;
                }
            }

            if(flag)
            {
                count++;
            }
        }

        return count;
    }
}