class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int x : freq){
            if(x == 0) continue;
            pq.add(x);
            if(pq.size() > k) pq.poll();
        }
        int keep = 0;
        for(int x : pq){
            keep += x;
        }
        return s.length() - keep;
    }
}
