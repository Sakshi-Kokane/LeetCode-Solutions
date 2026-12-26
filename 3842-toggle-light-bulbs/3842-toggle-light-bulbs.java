class Solution 
{
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        ArrayList<Integer> result = new ArrayList<>();
        boolean arr[] = new boolean[101];
        for(int i=0; i<bulbs.size(); i++)
        {
            int bulb=bulbs.get(i);
            arr[bulb]=!arr[bulb];
        }
        for(int i=1; i<=100; i++)
        {
            if(arr[i]==true)
            {
                result.add(i);
            }
        }
        return result;
    }
}