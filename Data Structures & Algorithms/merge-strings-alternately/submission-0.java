class Solution {
    public String mergeAlternately(String word1, String word2) {
        int n1=word1.length();
        int n2=word2.length();
        StringBuilder sb=new StringBuilder();
        int i=0,j=0;
        while(i<n1 && j<n2){
            sb.append(word1.charAt(i));
            i++;
            sb.append(word2.charAt(j));
            j++;
        }
        if(i<n1)sb.append(word1.substring(i));
        else if(j<n2)sb.append(word2.substring(j));

        return sb.toString();
    }
}