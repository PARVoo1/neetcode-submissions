class Solution {
    public int[] productExceptSelf(int[] nums) {

        int [] prefix=new int[nums.length];
        int runningRightProduct=1;

        for (int i=0; i<nums.length;i++){

            if(i==0){
                prefix[0]=1;
            }else{
                prefix[i]=prefix[i-1]*nums[i-1];
            }
        } 
        for(int i=nums.length-1;i>=0;i--){

            prefix[i]=prefix[i]*runningRightProduct;
            runningRightProduct*=nums[i];

        }

        return prefix;
        
    }
}  
