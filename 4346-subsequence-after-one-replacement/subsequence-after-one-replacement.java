class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // pref[i]: smallest index in t that matches s[i] after matching s[0..i-1], or m if impossible
        int[] pref = new int[n];
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            char target = s.charAt(i);
            while (tIdx < m && t.charAt(tIdx) != target) {
                tIdx++;
            }
            if (tIdx < m) {
                pref[i] = tIdx;
                tIdx++;
            } else {
                pref[i] = m;
            }
        }

        // Already a subsequence without any replacement
        if (pref[n - 1] < m) {
            return true;
        }

        // suff[i]: largest index in t that matches s[i] before matching s[i+1..n-1], or -1 if impossible
        int[] suff = new int[n];
        tIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            char target = s.charAt(i);
            while (tIdx >= 0 && t.charAt(tIdx) != target) {
                tIdx--;
            }
            if (tIdx >= 0) {
                suff[i] = tIdx;
                tIdx--;
            } else {
                suff[i] = -1;
            }
        }

        // Try replacing s[i] with any character
        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == n - 1) ? m : suff[i + 1];

            if (left < m && right >= 0 && right - left >= 2) {
                return true;
            }
        }

        return false;
    }
}