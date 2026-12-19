class Solution {
    public boolean isPrefixString(String s, String[] words)
    {
        String newstring = "";

        for(int i = 0; i < words.length; i++)
        {
            newstring += words[i];

            if(newstring.equals(s))
                return true;

            if(newstring.length() > s.length())
                return false;
        }

        return false;
    }
}