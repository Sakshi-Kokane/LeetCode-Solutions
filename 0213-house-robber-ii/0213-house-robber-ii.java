class Solution {
    public int rob(int[] nums) 
    {
        if(nums.length==1)
        {
            return nums[0];
        }
        if(nums.length==2)
        {
            return Math.max(nums[0], nums[1]);
        }
       
        int dp11=nums[0];
        int dp12=Math.max(nums[0], nums[1]);

        int dp21=0;
        int dp22=nums[1];

        for(int i=2; i<nums.length-1; i++)
        {
            int current = Math.max(nums[i]+dp11, dp12);
            dp11=dp12;
            dp12=current;
        }

        for(int i=2; i<nums.length; i++)
        {
            int current = Math.max(nums[i]+dp21, dp22);
            dp21=dp22;
            dp22=current;
        }

        return Math.max(dp12, dp22);
    }
}