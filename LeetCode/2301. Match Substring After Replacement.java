class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[256][256];
        for (int c = 0; c < 256; c++) {//a char can always remain unchanged
            can[c][c] = true;
        }        
        for (char[] map : mappings) {//direct replacements
            char oldChar = map[0];
            char newChar = map[1];
            can[oldChar][newChar] = true;
        }
        int n = s.length();
        int m = sub.length();
        //ok so this is where i was a bit wrong
        for (int start = 0; start + m <= n; start++) {
            boolean ok = true;

            for (int j = 0; j < m; j++) {
                char from = sub.charAt(j);
                char to = s.charAt(start + j);

                if (!can[from][to]) {
                    ok = false;
                    break;
                }
            }

            if (ok) return true;
        }

        return false;
    }
}
