public class IIKeysKeyboard {
    public static int minSteps(int n) {
        if(n==1) return 0;
        int[][] dp = new int[n+1][n+1/2];
        return 1+findMinSteps(n, 1, 1, dp);
    }

    private static int findMinSteps(int targetLength, int currentLength, int clipboardLength,
                                    int[][] dp) {
        if (currentLength == targetLength) return 0;
        if (currentLength > targetLength) return Integer.MAX_VALUE / 2;

        if(dp[currentLength][clipboardLength]!=0) {
            return dp[currentLength][clipboardLength];
        }

        int copyAndPaste = 2 + findMinSteps(targetLength, currentLength * 2, currentLength, dp);
        int pasteOnly = 1 + findMinSteps(targetLength, currentLength + clipboardLength, clipboardLength, dp);

        return dp[currentLength][clipboardLength] =  Math.min(copyAndPaste, pasteOnly);
    }
    public static void main(String[] args) {
        System.out.println(minSteps(8));
    }
}
