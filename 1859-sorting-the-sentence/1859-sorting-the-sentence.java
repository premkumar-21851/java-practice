

class Solution {
    public String sortSentence(String s) {
        String[] array = s.split(" ");

        for(int i=0;i<array.length;i++)
        {
            for(int j=i+1;j<array.length;j++)
            {
            if(array[i].charAt(array[i].length()-1) > array[j].charAt(array[j].length()-1))
                {
                    String temp = array[i];
                    array[i]=array[j];
                    array[j]=temp;
                }
            }
        }

        for(int i=0;i<array.length;i++)
        {
            array[i]=array[i].substring(0,array[i].length()-1);
        }

        return String.join(" ",array);
    }
}