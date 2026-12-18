class Solution {
    public String countAndSay(int n) {
        String result = "1";

        for (int i = 1; i < n; i++) {
            StringBuilder next = new StringBuilder();
            int len = result.length();
            int count = 1;

            for (int j = 1; j < len; j++) {
                if (result.charAt(j) == result.charAt(j - 1)) {
                    count++;
                } else {
                    next.append(count).append(result.charAt(j - 1));
                    count = 1;
                }
            }
            // Append the final run of characters
            next.append(count).append(result.charAt(len - 1));
            result = next.toString();
        }

        return result;
    }
}