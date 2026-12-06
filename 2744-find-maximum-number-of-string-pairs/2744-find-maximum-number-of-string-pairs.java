class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int count=0;
        for(int i=0;i<words.length;i++)
        {
            String rev="";
            for(int j=words[i].length()-1;j>=0;j--)
            {
                rev+=words[i].charAt(j);
            }
            for(int k=i+1;k<words.length;k++){
            if(words[k].equals(rev))
            {
                count++;
                break;
            }
            }
        }

        return count;
    }
}