class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer,Integer>map=new HashMap<>();

        for(int i:nums){

            map.put(i,map.getOrDefault(i,0)+1);
        
        }

        PriorityQueue<Integer>q=new PriorityQueue<>((a,b)-> map.get(b)-map.get(a));
        q.addAll(map.keySet());

        int[] result=new int[k];

        for(int i=0;i<k;i++){
            result[i]=q.poll();
        }

        return result;

    }
}