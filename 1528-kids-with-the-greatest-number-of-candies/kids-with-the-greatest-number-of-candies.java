class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> li= new ArrayList<>();
        int max=0;
        for(int i=0;i<candies.length;i++)
        {
            max=Math.max(max,candies[i]);
        }
        int p=max;
        for(int i=0;i<candies.length;i++)
        {
            int sum=candies[i]+extraCandies;
            if(sum>=p)
            {
                li.add(true);
            }
            else
            {
                li.add(false);
            }
        }return li;
    }
}