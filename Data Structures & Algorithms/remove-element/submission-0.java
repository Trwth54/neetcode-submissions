class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;

        int[] newArray = new int[nums.length];
        
        for (int element : nums)
        {
            if (element != val)
            {
                newArray[k] = element;
                k++;
            }
        }

        for (int i = 0; i < nums.length; i++)
        {
            nums[i] = newArray[i];
        }

        return k;
    }
}