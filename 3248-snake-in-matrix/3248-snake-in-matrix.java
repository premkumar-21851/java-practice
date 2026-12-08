class Solution {
    public int finalPositionOfSnake(int n, List<String> commands) {
        int count=0;

        for(int i=0;i<commands.size();i++)
        {
            if(commands.get(i).equals("RIGHT"))
            {
                count+=1;
            }
            else if(commands.get(i).equals("LEFT"))
            {
                count-=1;
            }
            else if(commands.get(i).equals("DOWN"))
            {
                count+=n;
            }
            else
            {
                count-=n;
            }
        }

        return count;
    }
}