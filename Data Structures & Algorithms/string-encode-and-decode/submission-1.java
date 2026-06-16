class Solution {

    public String encode(List<String> strs) {

        StringBuilder encodedString= new StringBuilder();

        for(String s:strs){
            
            encodedString.append(s.length()).append('#').append(s);
            
        }

        return encodedString.toString();

    }

    public List<String> decode(String str) {

        List<String>decodedString=new ArrayList<>();

        int i=0;
        while(i<str.length()){
            int j=i;

            while(str.charAt(j)!='#'){
                j++;
            }

            int length=Integer.parseInt(str.substring(i,j));

            int startString=j+1;

            decodedString.add(str.substring(startString, startString+length));
            i=startString+length;
        }

        return decodedString;

    

    }
}
