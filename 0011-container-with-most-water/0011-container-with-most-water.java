class Solution 
{
    public int maxArea(int[] height) 
    {
        int left=0;
        int right=height.length-1;
        int max=0;
        while(left<=right)
        {
            int min = Math.min(height[left], height[right]);
            int water=min*(right-left);
            max=Math.max(max, water);
            if(height[left]>height[right])
            {
                right--;
            }
            else
            {
                left++;
            }
        }
        return max;
    }
}