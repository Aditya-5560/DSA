class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count = 0;
        int[] paddedflowerbed = new int[flowerbed.length + 2];
        for(int i =0; i<flowerbed.length; i++)
        {
            paddedflowerbed[i+1] = flowerbed[i];
        }
        for(int i = 1; i<paddedflowerbed.length-1; i++)
        {
            if(paddedflowerbed[i] == 0)
            {
                if(paddedflowerbed[i-1] == 0 && paddedflowerbed[i+1] == 0)
                {
                    paddedflowerbed[i] = 1;
                    count++;
                }
            } 
        }
        return count >= n;
    }
}