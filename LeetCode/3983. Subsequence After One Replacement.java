//tbh i couldnt come up with any proper idea for this so i used deepseek

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // Positions of each character in t
        List<Integer>[] pos = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            pos[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            pos[t.charAt(i) - 'a'].add(i);
        }

        int INF = m + 1;

        // pref[i] = earliest exclusive end position in t
        // after matching s[0..i-1]
        int[] pref = new int[n + 1];
        pref[0] = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            List<Integer> list = pos[c];

            if (pref[i] > m) {
                pref[i + 1] = INF;
                continue;
            }

            int idx = lowerBound(list, pref[i]);
            if (idx == list.size()) {
                pref[i + 1] = INF;
            } else {
                pref[i + 1] = list.get(idx) + 1;
            }
        }

        // suff[i] = latest start index in t such that s[i..] can be matched
        int[] suff = new int[n + 1];
        suff[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            int c = s.charAt(i) - 'a';
            List<Integer> list = pos[c];

            int idx = lowerBound(list, suff[i + 1]) - 1;

            if (idx < 0) {
                suff[i] = -1;
            } else {
                suff[i] = list.get(idx);
            }
        }

        // No replacement needed
        if (pref[n] <= m) {
            return true;
        }

        // Try replacing exactly one character at index i
        for (int i = 0; i < n; i++) {
            if (pref[i] <= m && suff[i + 1] >= 0 && pref[i] < suff[i + 1]) {
                return true;
            }
        }

        return false;
    }

    // First index in sorted list with value >= target
    private int lowerBound(List<Integer> list, int target) {
        int lo = 0, hi = list.size();

        while (lo < hi) {
            int mid = (lo + hi) / 2;

            if (list.get(mid) < target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return lo;
    }
}
