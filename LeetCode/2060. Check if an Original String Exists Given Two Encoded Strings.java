class Solution {
    private String s1, s2;
    private int n, m;
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.memo = new HashMap<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean result = false;

        // Parse digits from s1
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = 0; k < 3 && i + k < n; k++) {
                char c = s1.charAt(i + k);
                if (!Character.isDigit(c)) break;

                num = num * 10 + (c - '0');
                if (dfs(i + k + 1, j, diff + num)) {
                    result = true;
                    break;
                }
            }
        }

        // Parse digits from s2
        if (!result && j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = 0; k < 3 && j + k < m; k++) {
                char c = s2.charAt(j + k);
                if (!Character.isDigit(c)) break;

                num = num * 10 + (c - '0');
                if (dfs(i, j + k + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        // Match letters
        if (!result) {
            if (diff == 0) {
                if (i < n && j < m
                        && !Character.isDigit(s1.charAt(i))
                        && !Character.isDigit(s2.charAt(j))
                        && s1.charAt(i) == s2.charAt(j)) {
                    result = dfs(i + 1, j + 1, 0);
                }
            } else if (diff > 0) {
                // s1 is ahead; consume a letter from s2
                if (j < m && !Character.isDigit(s2.charAt(j))) {
                    result = dfs(i, j + 1, diff - 1);
                }
            } else {
                // s2 is ahead; consume a letter from s1
                if (i < n && !Character.isDigit(s1.charAt(i))) {
                    result = dfs(i + 1, j, diff + 1);
                }
            }
        }

        memo.put(key, result);
        return result;
    }
}
