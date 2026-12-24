class Solution {
    public boolean increasingTriplet(int[] nums) 
    {
        int n=nums.length;
        if(n<3)
        {
            return false;
        }
        int first=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        for(int i=0; i<n; i++)
        {
            if(nums[i]<first)
            {
                first=nums[i];
            }
            else if (nums[i]>first && nums[i]<=second)
            {
                second = nums[i];
            }
            else if(nums[i]>first && nums[i]>second)
            {
                return true;
            }
        }
        return false;
    }
}