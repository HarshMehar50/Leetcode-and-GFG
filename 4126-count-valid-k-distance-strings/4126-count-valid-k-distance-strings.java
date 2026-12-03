class Solution {
    static final int mod = 1000000007;
    public int countValidStrings(int n, int k) {
        long ans = 1;
        boolean[] mark = new boolean[n];
        for(int i = 0; i < k; i++){
            ans = (ans*26)%mod;
        }
        for(int i = k; i < n; i++){
            ans = (ans*25)%mod;
        }
        return (int)ans;
    }
}