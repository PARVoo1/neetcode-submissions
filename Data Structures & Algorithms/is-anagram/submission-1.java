class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
            }

        int a[]=new int[26];
        int b[]=new int [26];

        char[] word=s.toCharArray();
        char[] wordb=t.toCharArray();

        for(int i=0;i<word.length;i++){

            a[word[i]-'a']++;

        }

        for(int i=0;i<wordb.length;i++){

            b[wordb[i]-'a']++;

        }

        if(Arrays.equals(a,b)){
            return true;
        }
        return false;



    }
}
