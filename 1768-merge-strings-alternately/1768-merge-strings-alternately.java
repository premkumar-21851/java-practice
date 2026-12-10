class Solution {
    public String mergeAlternately(String word1, String word2) {
        int l1 = word1.length();
        int l2 = word2.length();

        String result="";
        if(l1==l2)
        {
            for(int i=0;i<l1;i++)
            {
                result+=word1.charAt(i);
                result+=word2.charAt(i);
            }
        }
        else if(l1<l2)
        {
            for(int i=0;i<l1;i++)
            {
                result+=word1.charAt(i);
                result+=word2.charAt(i);            
            }

            result+=word2.substring(l1);
        }
        else
        {
            for(int i=0;i<l2;i++)
            {
                result+=word1.charAt(i);
                result+=word2.charAt(i);            
            }

            result+=word1.substring(l2);
        }

        return result;
    }
}