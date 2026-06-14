class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer>frequencyA=new HashMap<>();
        Map<Character, Integer>frequencyB=new HashMap<>();

        for (char c:s.toCharArray()){
            if (frequencyA.containsKey(c)){
                frequencyA.put(c,frequencyA.get(c)+1);
            }
            else{
                frequencyA.put(c,1);
            }
        }
         for (char c:t.toCharArray()){
            if (frequencyB.containsKey(c)){
                frequencyB.put(c,frequencyB.get(c)+1);
            }
            else{
                frequencyB.put(c,1);
            }
        }
        if(frequencyA.equals(frequencyB)){
            return true;
        }
        return false;

    }
}
