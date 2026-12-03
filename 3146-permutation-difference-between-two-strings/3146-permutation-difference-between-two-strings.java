
class Solution {
    public int findPermutationDifference(String s, String t) {
        int sum=0;

        for(int i=0;i<s.length();i++)
        {
            int index1=i;
            int index2=t.indexOf(s.charAt(i));
            
            sum+=Math.abs(index1-index2);
        }

        return sum;
    }
}