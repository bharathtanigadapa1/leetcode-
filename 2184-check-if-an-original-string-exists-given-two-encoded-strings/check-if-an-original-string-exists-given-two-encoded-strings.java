import java.util.HashSet;
import java.util.Set;

class Solution {
    private String s1, s2;
    private int n, m;
    private Set<String> visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.visited = new HashSet<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;
        if (!visited.add(key)) {
            return false;
        }

        // Expand a digit run in s1 (adds to diff)
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
            return false;
        }

        // Expand a digit run in s2 (subtracts from diff)
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
            return false;
        }

        // Both at letters and aligned
        if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                return dfs(i + 1, j + 1, 0);
            }
            return false;
        }

        // s1 has extra wildcard length -> consume s2's letter
        if (diff > 0 && j < m) {
            return dfs(i, j + 1, diff - 1);
        }

        // s2 has extra wildcard length -> consume s1's letter
        if (diff < 0 && i < n) {
            return dfs(i + 1, j, diff + 1);
        }

        return false;
    }
}