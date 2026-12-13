class Solution {
    public String replaceDigits(String s) {
        char[] chArray = s.toCharArray();
        for(int i=1;i<chArray.length;i+=2){
            chArray[i] = (char) (chArray[i-1] + (chArray[i]-'0'));
        }
        return new String(chArray);
    }
}
