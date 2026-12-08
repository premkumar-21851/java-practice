class Solution {
    public String replaceDigits(String s) {
        
        char[] array = s.toCharArray();
        for(int i=1;i<array.length;i++)
        {
            if(Character.isDigit(array[i]))
            {
                int in = array[i]-'0';
                array[i]=(char)(array[i-1]+in);
            }
        }

        return new String(array);
    }
}