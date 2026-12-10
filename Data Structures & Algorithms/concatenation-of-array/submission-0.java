class Solution {
    public int[] getConcatenation(int[] nums) 
    {
        int arrayIndex = 0;
        int[] ans = new int[nums.length * 2];

        for (int i = 0; i < nums.length; i++)
        {
            ans[arrayIndex] = nums[i];
            arrayIndex++;
        }

        for (int i = 0; i < nums.length; i++)
        {
            ans[arrayIndex] = nums[i];
            arrayIndex++;
        }

        return ans;
    }
}