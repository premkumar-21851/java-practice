class Solution {
    public String clearDigits(String s) {

        StringBuilder sb = new StringBuilder(s);

        for(int i = 0; i < sb.length(); i++)
        {
            char c1 = sb.charAt(i);

            if(Character.isDigit(c1))
            {
                sb.deleteCharAt(i);  
                sb.deleteCharAt(i-1); 

                i = i - 2;
            }
        }

        return sb.toString();
    }
}