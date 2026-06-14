class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int start=0;
        // int end=nums.length-1;
        // while(start<end){
        //     if(nums[start]+nums[end]==target){
        //         return new int[]{start,end};
        //     }else if(nums[start]+nums[end]>target){
        //         end--;
        //     }
        //     else{
        //         start++;
        //     }
            
        // }
        // return null;
        Map<Integer,Integer>map=new HashMap<>();
        for (int i=0;i<nums.length;i++){
            int complement=target-nums[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement),i};
            }
            else{
                map.put(nums[i],i);
            }
        }
        return new int[]{};
    }
}
