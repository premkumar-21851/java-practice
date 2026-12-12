class Solution {
    boolean isPrefixAndSuffix(String s1,String s)
    {
        return s.startsWith(s1) && s.endsWith(s1);
    }
    public int countPrefixSuffixPairs(String[] words)
    {
        int count=0;
        for(int i=0;i<words.length;i++)
        {
            for(int j=i+1;j<words.length;j++)
            {
                if(isPrefixAndSuffix(words[i],words[j]))
                {
                    count++;
                }
            }
        }

        return count;
    }
}