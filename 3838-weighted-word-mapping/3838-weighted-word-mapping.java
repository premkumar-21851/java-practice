class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        String result = "";
        char[] nor={'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
        char[] rev={'z','y','x','w','v','u','t','s','r','q','p','o','n','m','l','k','j','i','h','g','f','e','d','c','b','a'};

        ArrayList<Character> nlist = new ArrayList<>();
        for(char c:nor)
        {
            nlist.add(c);
        }

        ArrayList<Character> rlist = new ArrayList<>();

        for(char c:rev)
        {
            rlist.add(c);
        }

        for(int i=0;i<words.length;i++)
        {
            int sum=0;
            for(int j=0;j<words[i].length();j++)
            {
                char c=words[i].charAt(j);
                int ind = nlist.indexOf(c);

                sum+=weights[ind];
            }

            result+=rlist.get(sum%26);   
        }

        return result;
    }
}