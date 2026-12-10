class Solution {
    public int climbStairs(int n) {
        ArrayList<Integer> numberList = new ArrayList<Integer>();
        numberList.add(0); // 0 is always the first term
        numberList.add(1); // 1 is always the second term

        int indexOne = 0;
        int indexTwo = 1;
        int sum = 0; //result of first two indices

        for (int i = 0; i < n; i++)
        {
            sum = numberList.get(indexOne) + numberList.get(indexTwo);

            numberList.add(sum); // append to list

            indexOne++;
            indexTwo++;
        }

        return sum;
    }
}
