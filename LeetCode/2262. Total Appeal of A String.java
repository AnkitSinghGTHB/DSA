class Solution {
    public long appealSum(String s) {
        //first i thought it was easy, now i see substrings, im sad
        //uh, dp?
        //dp[i,j]=unique from substr i to j
        //dp[0,0]=0
        //dp[i,j] -> i, j:k>i dp[i,j-1]+char(check in subset unique)
        //so basically i maintain a hashmap with each dp iter?
        //okay but that dp would be n^2
        //so we need diff apprch
        //instead of storing each char in substr, we can check it's latest
        //contribution every iteration
        int[] last = new int[26]; //char idx arr 
        Arrays.fill(last, -1);
        long ans = 0;
        long currSum = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a'; //char idx
            currSum -= last[c] + 1; //rem old contri of this char
            last[c] = i; //upd last occurence
            currSum += last[c] + 1;
            ans += currSum;
        }
        return ans;
    }
}
