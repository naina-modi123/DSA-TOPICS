class Solution {
    private boolean areConsecutive(char a, char b){
        int diff = Math.abs(a-b);
        return diff == 1 || diff == 25;
    }
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int len = sb.length();
            if(len > 0 && areConsecutive(sb.charAt(len-1),ch)){
                sb.deleteCharAt(len-1);
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
