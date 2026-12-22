class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character , Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            map.put(s.charAt(i) , 0);
        }
        for(int i = 0; i < s.length(); i++){
            int v = map.get(s.charAt(i));
            map.put(s.charAt(i) , v+1);
        }
        int cd = map.size();
        if(cd <= k)
            return 0;
        else{
            PriorityQueue<int[]> pq = new PriorityQueue<int[]>((x , y)->Integer.compare(x[1] , y[1]));
            for(Character c : map.keySet()){
                pq.offer(new int[]{(int)c , map.get(c)});
            }
            int ans = 0;
            for(int i = 0; i < cd-k; i++){
                ans += pq.peek()[1];
                pq.poll();
            }
            return ans;
        }
    }
}