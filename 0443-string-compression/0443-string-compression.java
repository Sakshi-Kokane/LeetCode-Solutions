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
                String str = String.valueOf(count);
                for(int j=0; j<str.length(); j++)
                {
                    chars[index++]=str.charAt(j);
                }

            }
        }
        return index;
    }
}