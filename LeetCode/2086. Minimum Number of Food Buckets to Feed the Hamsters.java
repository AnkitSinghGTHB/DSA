class Solution {
    public int minimumBuckets(String hamsters) {
        //in case if there are 3 consecutive hamsters then i return -1
        //for all empty spaces we can fill food, but there could be such that there
        //extra food, thats not optiml then
        //what if there is no extra space for food, more hamsters than food, then -1?
        //oh wait, one bucket can feed two hamsters too
        //i was a bit confused by the greedy logic about the left check after right
        //so had to ask deepseek
        int n = hamsters.length();
        char[] s = hamsters.toCharArray();
        int buckets = 0;
        for (int i = 0; i < n; i++) {
            if (s[i] != 'H') continue;
            if (i > 0 && s[i - 1] == 'B') continue; //alr fed by a bkt on left          
            if (i + 1 < n && s[i + 1] == '.') { //try to place bkt on right
                s[i + 1] = 'B';
                buckets++;
            }            
            else if (i > 0 && s[i - 1] == '.') { //else try left
                s[i - 1] = 'B';
                buckets++;
            }            
            else { //no empty neighbor
                return -1;
            }
        }
        return buckets;

    }
}
