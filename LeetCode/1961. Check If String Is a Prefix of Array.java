class Solution {
    public boolean isPrefixString(String s, String[] words) {
        //need to check whether s equals the concatenation of the first k words in words, for some k >= 1
        //so can do using stringbuilder, building theconcat incrementlly
        //so we, append words[i] one by one
        //if the built string becomes longer than s, return false
        //if it becomes exactly equal to s, return true
        //if all words are used and we never equal s, return false
        StringBuilder built = new StringBuilder();
        for (String word : words) {
            built.append(word);
            if (built.length() > s.length()) {
                return false;
            }
            if (built.length() == s.length()) {
                return built.toString().equals(s);
            }
        }
        return false;
    }
}
