class Solution {
    public String reversePrefix(String s, int k) {
        if(k==1)
        {
            return s;
        }
        else
        {
            String result="";
            int i=0;
            while(i<k)
            {
                result+=s.charAt(k-1-i);
                i++;
            }
            String remain = s.substring(k);
            return result+remain;
        }
    }
}