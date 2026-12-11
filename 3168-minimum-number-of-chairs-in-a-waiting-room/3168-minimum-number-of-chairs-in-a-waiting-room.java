class Solution {
    public int minimumChairs(String s) {
        int chair=0;
        int peop=0;

        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='E')
            {
                peop+=1;
                if(chair<peop)
                {
                    chair+=1;
                }
            }
            else
            {
                peop-=1;
            }
        }

        return chair;
    }
}