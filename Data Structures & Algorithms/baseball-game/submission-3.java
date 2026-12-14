class Solution {
    public int calPoints(String[] operations) 
    {
        int x = 0;

        ArrayList<Integer> records = new ArrayList<>();

        for (String score : operations)
        {
            System.out.println("Case (" + operations[records.size()] + "): " + records);
            
            switch (score)
            {
                default: // add value to x
                    records.add(Integer.valueOf(score));
                    break;

                case "+": // add previous two scores
                    if (records.size() >= 2)
                    {
                        System.out.println("Adding: " + (records.get(records.size() - 1)) + " + " + (records.get(records.size() - 2)));
                        records.add(records.get(records.size() - 1) + records.get(records.size() - 2));
                        break;
                    }
                    else
                        break;

                case "C":
                    if (records.size() >= 1) // remove newest element
                    {
                        System.out.println("Removing: " + (records.size() - 1));
                        records.remove(records.size() - 1);
                        break;
                    }
                    else
                        break;

                case "D":
                    if (records.size() >= 1)
                        records.add(records.get(records.size() - 1) * 2);
                    else
                        break;
            }
        }

        for (int item : records) // add up total
        {
            x += item;
        }

        return x;
    }
}