class Solution {
    public int findCenter(int[][] edges) {
        int u = edges.length;
        int v = edges[0].length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int[] edge : edges){
            int m = edge[0];
            int n = edge[1];
            map.put(m,map.getOrDefault(m,0)+1);
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int key : map.keySet()){
            if(map.get(key) == u){
                return key;
            }
        }
        return -1;
    }
}
