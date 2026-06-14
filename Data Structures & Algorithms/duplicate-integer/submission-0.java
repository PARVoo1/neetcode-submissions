class Solution {
    public boolean hasDuplicate(int[] nums) {
        // for(int i=0;i<nums.length;i++){
        //     int current=nums[i];
        //     for(int j=i+1 ;j<nums.length;j++){
        //         if(current==nums[j]){
        //             return true;
        //         }

        //     }
        // }
        Set<Integer>a=new HashSet<>();

    for(int num:nums){
        if(a.contains(num)){
            return true;
        }
        else{
            a.add(num);
        }
    }

        return false;

        
    }
}