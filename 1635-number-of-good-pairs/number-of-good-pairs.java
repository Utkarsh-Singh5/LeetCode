class Solution {
    public int numIdenticalPairs(int[] nums) {
        ArrayList<Integer> bi= new ArrayList<>();
        int c=0;
        for(int i=0;i<nums.length;i++)
        {
            ArrayList<Integer> li=new ArrayList<>();
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]==nums[j] && i<nums.length-1)
                {
                    c++;
                    li.add(c);
                }
            }bi.addAll(li);
        }return bi.size();
    }
}