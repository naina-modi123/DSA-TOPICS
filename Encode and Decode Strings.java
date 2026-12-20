class Solution {

    public String encode(String arr[]) {
        // write your logic to encode the strings
        StringBuilder sb = new StringBuilder();
        for(String str : arr){
            sb.append(str.length());
            sb.append("#");
            sb.append(str);
        }
        return sb.toString();
    }

    public ArrayList<String> decode(String s) {
        // write your logic to decode the string
        ArrayList<String> ans = new ArrayList<>();
        int i=0;
        while(i < s.length()){
            StringBuilder sb = new StringBuilder();
            while(s.charAt(i) != '#'){
                sb.append(s.charAt(i));
                i++;
            }
            i++;
            int len = Integer.parseInt(sb.toString());
            ans.add(s.substring(i, i+len));
            i = i+len;
        }
        return ans;
    }
}
