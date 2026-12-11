class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length() > t.length())
        return false;
        /*TreeSet<Integer>[] l = new TreeSet[26];
        for(int i = 0; i < 26; i++){
            l[i] = new TreeSet<>();
        }
        for(int i = 0; i < t.length(); i++){
            l[t.charAt(i) - 'a'].add(i);
        }
        int li = -1;
        int cnf = 0;
        int[] ri = new int[s.length()];
        for(int i = 0; i < s.length(); i++){
            Integer ni = l[s.charAt(i)-'a'].higher(li);
            if(ni != null)
            ri[i] = ni;
            else
            ri[i] = -1;
            if(ni == null)
            cnf++;
            if(ri[i] != -1)
            li = ni;
        }
        if(cnf == 1){
            int[] range = {0 , t.length()-1};
            for(int i = 0; i < s.length(); i++){
                if(ri[i] == -1){
                    if(i-1 >= 0)
                    range[0] = ri[i-1];
                    if(i+1 < t.length())
                    range[1] = ri[i+1];
                    break;
                }
            }
            return range[1]-range[0] > 1;
        }else
        return false;*/
        int n = s.length();
    int m = t.length();

    if (n > m + 1) return false;

    int[] left = new int[n];
    int[] right = new int[n];

    // Find earliest matching positions from left to right
    int j = 0;

    for (int i = 0; i < n; i++) {
        while (j < m && t.charAt(j) != s.charAt(i)) {
            j++;
        }

        if (j == m) {
            left[i] = -1;
        } else {
            left[i] = j++;
        }
    }

    // Already a subsequence
    if (left[n - 1] != -1) return true;

    // Find latest matching positions from right to left
    j = m - 1;

    for (int i = n - 1; i >= 0; i--) {
        while (j >= 0 && t.charAt(j) != s.charAt(i)) {
            j--;
        }

        if (j < 0) {
            right[i] = -1;
        } else {
            right[i] = j--;
        }
    }

    // Try replacing each character
    for (int i = 0; i < n; i++) {
        if (i > 0 && left[i - 1] == -1) continue;

        if (i < n - 1 && right[i + 1] == -1) continue;

        int l = (i == 0) ? -1 : left[i - 1];
        int r = (i == n - 1) ? m : right[i + 1];

        if (r - l > 1) {
            return true;
        }
    }

    return false;
    }
}