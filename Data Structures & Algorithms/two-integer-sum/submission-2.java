class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer>a=new HashMap<>();

        for(int i =0;i<nums.length;i++){

            int x=target-nums[i];

            if(a.containsKey(x)){
                return new int[]{a.get(x), i};
            }
            a.put(nums[i], i);

        
        }
        return new int[]{};
        
    }
}
