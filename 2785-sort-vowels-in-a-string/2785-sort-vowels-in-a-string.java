class Solution {
    public String sortVowels(String s) {
        ArrayList<Character> list = new ArrayList<>();

        for(int i=0;i<s.length();i++)
        {
            char c = s.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
            {
                list.add(c);
            }
        }

        list.sort(null);
        int j=0;

        char[] array = s.toCharArray();

        for(int i=0;i<s.length();i++)
        {
            char c = s.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
            {
                array[i]=list.get(j);                
                j++;
            }
        }

        return new String(array); 
    }
}