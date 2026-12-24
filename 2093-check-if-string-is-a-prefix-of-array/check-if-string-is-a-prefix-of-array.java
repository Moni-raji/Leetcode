class Solution {
    public boolean isPrefixString(String s, String[] words) {
        if(s.length()<words[0].length()) return false;
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(sb.length()<s.length() && i<words.length){
            sb.append(words[i]);
            i++;
        }
        if(sb.length()==s.length() && sb.toString().equals(s)) return true;
        return false;

    }
}