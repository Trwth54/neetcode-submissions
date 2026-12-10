class Solution {
    public int findMaxConsecutiveOnes(int[] nums) 
    {
        int count = 0;
        int max = 0;

        for (int element : nums)
        {
            if (element == 1)
            {
                count++;
                if (count > max)
                    max = count;
            }
            else if (element == 0)
            {
                count = 0;
            }
        }

        return max;
    }
}