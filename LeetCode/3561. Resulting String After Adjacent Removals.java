class Solution {
    public String resultingString(String s) {
        //ok so like valid parenthesis, but i cant really figure out the priority
        //leftmost they say, then i again check for valid pairs, then remove, repeat
        //need a char checking, for parenthesis we hardcoded the if cases
        //here then how are we gonna do the char checking? c-1 type?
        //if so then we need a different way for za and az checkign ig???

        //so we use stringbuilder as a stack
        //then also for continuity check chars a-b should be 1, circularly a-b =25
        //then final stringbuilder will be the result

        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                int diff = Math.abs(top - c);
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }
            stack.append(c);
        }
        return stack.toString();
    }
}
