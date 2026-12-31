class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer , List<Integer>> adj = new HashMap<>();
        for(int i = 1; i <= edges.length+1; i++){
            adj.put(i , new ArrayList<>());
        }
        for(int[] e : edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        for(int i = 1; i <= edges.length+1; i++){
            if(adj.get(i).size() == edges.length)
            return i;
        }
        return -1;
    }
}