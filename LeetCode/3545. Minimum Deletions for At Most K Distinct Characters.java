class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) counts.add(f);
        }
        if (counts.size() <= k) return 0; //alr has at most k distinct chars
        Collections.sort(counts); //rem characters with the smallest freqs
        int deletions = 0;
        int distinct = counts.size();
        for (int f : counts) {
            if (distinct <= k) break;
            deletions += f;
            distinct--;
        }
        return deletions;
    }
}
