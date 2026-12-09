class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }
        boolean[][] canReplace = new boolean[128][128];
        for (char[] pair : mappings) {
            canReplace[pair[0]][pair[1]] = true;
        }
        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char expected = sub.charAt(j);
                char actual = s.charAt(i + j);

                if (expected != actual && !canReplace[expected][actual]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}