import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] earliest = new int[n];
        Arrays.fill(earliest, m);
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr == m) {
                break;
            }
            earliest[i] = tPtr;
            tPtr++;
        }

        if (earliest[n - 1] < m) {
            return true;
        }

        int[] latest = new int[n];
        Arrays.fill(latest, -1);
        tPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tPtr >= 0 && t.charAt(tPtr) != s.charAt(i)) {
                tPtr--;
            }
            if (tPtr < 0) {
                break;
            }
            latest[i] = tPtr;
            tPtr--;
        }

        for (int i = 0; i < n; i++) {
            int leftEnd = (i == 0) ? -1 : earliest[i - 1];
            int rightStart = (i == n - 1) ? m : latest[i + 1];

            if (leftEnd < m && rightStart >= 0 && rightStart - leftEnd >= 2) {
                return true;
            }
        }

        return false;
    }
}