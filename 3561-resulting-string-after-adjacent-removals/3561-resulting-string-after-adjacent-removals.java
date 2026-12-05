
class Solution {
    public String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (stack.length() > 0) {

                char top = stack.charAt(stack.length() - 1);

                int diff = Math.abs(ch - top);

                if (diff == 1 || diff == 25) {

                    // Remove the previous character
                    stack.deleteCharAt(stack.length() - 1);

                    // Current character is also removed
                    continue;
                }
            }

            // Add current character
            stack.append(ch);
        }

        return stack.toString();
    }
}
