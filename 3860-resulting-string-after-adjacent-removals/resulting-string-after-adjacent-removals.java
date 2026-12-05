class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char c : s.toCharArray()) {
            int n = st.length();

            if (n > 0 && isConsecutive(st.charAt(n - 1), c)) {
                st.deleteCharAt(n - 1);
            } else {
                st.append(c);
            }
        }

        return st.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}