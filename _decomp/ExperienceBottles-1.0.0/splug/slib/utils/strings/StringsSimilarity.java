// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.strings;

import lombok.Generated;

public final class StringsSimilarity
{
    public static double calculate(final char[] array1, final char[] array2) {
        final int distance = calculateLevenshteinDistance(array1, array2);
        final int maxLength = Math.max(array1.length, array2.length);
        if (maxLength == 0) {
            return 100.0;
        }
        return (1.0 - distance / (double)maxLength) * 100.0;
    }
    
    private static int calculateLevenshteinDistance(final char[] array1, final char[] array2) {
        final int len1 = array1.length;
        final int len2 = array2.length;
        final int[][] dp = new int[len1 + 1][len2 + 1];
        for (int i = 0; i <= len1; ++i) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= len2; ++j) {
            dp[0][j] = j;
        }
        for (int i = 1; i <= len1; ++i) {
            for (int k = 1; k <= len2; ++k) {
                final int cost = (array1[i - 1] != array2[k - 1]) ? 1 : 0;
                dp[i][k] = Math.min(Math.min(dp[i - 1][k] + 1, dp[i][k - 1] + 1), dp[i - 1][k - 1] + cost);
            }
        }
        return dp[len1][len2];
    }
    
    @Generated
    private StringsSimilarity() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
