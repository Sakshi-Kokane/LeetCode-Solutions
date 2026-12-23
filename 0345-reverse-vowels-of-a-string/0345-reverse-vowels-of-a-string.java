class Solution 
{
    public String reverseVowels(String s) 
    {
        char str[] = s.toCharArray();
        int left =0;
        int right = str.length-1;
        while(left <= right)
        {
            while(left<right && !isVowel(str[left]))
            {
                left++;
            }
            while(left<right && !isVowel(str[right]))
            {
                right--;
            }
            char temp = str[left];
            str[left] = str[right];
            str[right] = temp;
            left++;
            right--;
        }
        return new String(str);
    }
    public boolean isVowel(char ch)
    {
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'||
           ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
           {
            return true;
           }
           return false;
    }
}