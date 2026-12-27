class Solution 
{
    public int compress(char[] chars) 
    {
        int i=0;
        int index=0;
        while(i<chars.length)
        {
            char ch=chars[i];
            int count=0;

            while(i<chars.length && chars[i]==ch)
            {
                count++;
                i++;
            }
            chars[index++]=ch;
            if(count>1)
            {
                int divisor=1;
                while(count/divisor>=10)
                {
                    divisor*=10;
                }
                while(divisor>0)
                {
                    chars[index++] = (char) ('0' + count / divisor);
                    count %= divisor;
                    divisor /= 10;
                }
            }
        }
        return index;
    }
}