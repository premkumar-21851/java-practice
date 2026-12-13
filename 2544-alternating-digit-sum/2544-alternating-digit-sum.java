class Solution
{
    int sum(int n)
    {
        int s = 0;
        while(n > 0)
        {
            s += n % 10;
            n = n / 10;
        }

        return s;
    }

    public int alternateDigitSum(int n)
    {
        String s = String.valueOf(n);

        String odds = "";
        String evens = "";

        for(int i = 0; i < s.length(); i++)
        {
            if(i % 2 == 0)
                odds += s.charAt(i);
            else
                evens += s.charAt(i);
        }

        int o = odds.isEmpty() ? 0 : Integer.parseInt(odds);
        int e = evens.isEmpty() ? 0 : Integer.parseInt(evens);

        return sum(o) - sum(e);
    }
}