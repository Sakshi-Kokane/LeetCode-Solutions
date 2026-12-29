class Solution 
{
    public int trap(int[] height) 
    {
        int n = height.length;
        if(n<0)
        {
            return 0;
        }
        int left=0;
        int right=n-1;
        int leftMax=height[left];
        int rightMax=height[right];
        int totalWater=0;
        while(left<right)
        {
            if(leftMax<rightMax)
            {
                left++;
                leftMax=Math.max(height[left], leftMax);
                totalWater+=leftMax-height[left];
            }
            else
            {
                right--;
                rightMax = Math.max(height[right], rightMax);
                totalWater+=rightMax-height[right];
            }

        }
        return totalWater;
    }
}