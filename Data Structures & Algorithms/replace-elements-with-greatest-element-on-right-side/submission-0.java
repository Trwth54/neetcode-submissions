class Solution {
    public int[] replaceElements(int[] arr)
    {
        for (int i = 0; i < arr.length - 1; i++)
        {
            int greatestElement = findGreatestElement(arr, i);
            arr[i] = greatestElement;
        }

        arr[arr.length - 1] = -1;

        return arr;
    }

    public int findGreatestElement(int[] arr, int index)
    {
        int greatestElement = 0;
        
        for (int i = index + 1; i < arr.length; i++)
        {
            if (arr[i] > greatestElement)
            {
                greatestElement = arr[i];
            }
        }

        return greatestElement;
    }
}