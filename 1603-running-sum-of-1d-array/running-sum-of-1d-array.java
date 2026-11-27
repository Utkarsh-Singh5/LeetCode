class Solution {
    public int[] runningSum(int[] nums) {
        // ArrayList<Integer> li= new ArrayList<>();
        // int sum=0;
        // for(int i=0;i<nums.length;i++)
        // {
        //     sum+=nums[i];
        //     li.add(sum);
        // }
        // int arr[]= new int[li.size()];
        // for(int i=0;i<li.size();i++)
        // {
        //     arr[i]=li.get(i);
        // }return arr;
        int arr[]= new int[nums.length];
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            sum+=nums[i];
            arr[i]=sum;
        }return arr;
    }
}