class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> list = new ArrayList<Boolean>();
        int max = max(candies);
        for(int i : candies)
        {
            if(i + extraCandies >= max)
            {
                list.add(true);
            }
            else
            {
                list.add(false);
            }
        }
        return list;
    }
    private int max(int[] candies)
    {
        int max = Integer.MIN_VALUE;
        for(int i : candies)
        {
            if(i > max)
            {
                max = i;
            }
        }
        return max;
    }
}