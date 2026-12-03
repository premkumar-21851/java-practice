class Solution {
    public String restoreString(String s, int[] indices) {
        String result="";

        ArrayList<Integer> list = new ArrayList<>();
        for(int num :indices)
        {
            list.add(num);
        }

        for(int i=0;i<list.size();i++)
        {
            result+=s.charAt(list.indexOf(i));
        }

        return result;
    }
}