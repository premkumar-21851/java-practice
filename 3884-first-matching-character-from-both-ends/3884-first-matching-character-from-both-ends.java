class Solution {
    public int firstMatchingIndex(String s) {
        int j=s.length()-1;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==s.charAt(j))
            {
                return Math.min(i,j);
               
            }
            j=j-1;
        }

        return -1;
    }
}