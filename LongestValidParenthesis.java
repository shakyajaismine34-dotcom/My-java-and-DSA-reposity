public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {
        int n = s.length();
        int[] dp = new int[n];
        int maxLength = 0;

        for (int i = 1; i < n; i++) {

            if (s.charAt(i) == ')') {

                if (s.charAt(i - 1) == '(') {
                    dp[i] = 2;

                    if (i >= 2) {
                        dp[i] += dp[i - 2];
                    }

                } else {
                    int prev = dp[i - 1];

                    if (i - prev - 1 >= 0 &&
                        s.charAt(i - prev - 1) == '(') {

                        dp[i] = dp[i - 1] + 2;

                        if (i - prev - 2 >= 0) {
                            dp[i] += dp[i - prev - 2];
                        }
                    }
                }

                maxLength = Math.max(maxLength, dp[i]);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s = ")()())";

        System.out.println(longestValidParentheses(s));
    }
}
