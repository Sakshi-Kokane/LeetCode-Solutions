class Solution 
{
    public boolean uniqueOccurrences(int[] arr) 
    {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++)
        {
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());     
        for(int i=0; i<list.size(); i++)
        {
            for(int j=i+1;  j<list.size(); j++)
            {
                if(list.get(i).equals(list.get(j)))
                {
                    return false;
                }
            }
        }
        return true;
    }
}