class Solution 
{
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) 
    {
        ArrayList<Boolean> result = new ArrayList<>();
        int max = candies[0];
        for(int a : candies)
        {
            if(a>=max)
            {
                max=a;
            }
        }
        for(int a : candies)
        {
            if((a+extraCandies)>=max)
            {
                result.add(true);
            }
            else
            {
                result.add(false);
            }
        }
        return result;
    }
}