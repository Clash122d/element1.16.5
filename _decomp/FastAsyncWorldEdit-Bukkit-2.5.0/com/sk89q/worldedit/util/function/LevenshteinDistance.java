// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.function;

import java.util.Locale;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import java.util.regex.Pattern;
import com.google.common.base.Function;

public class LevenshteinDistance implements Function<String, Integer>
{
    public static final Pattern STANDARD_CHARS;
    private final String baseString;
    private final boolean caseSensitive;
    private final Pattern replacePattern;
    
    public LevenshteinDistance(final String baseString, final boolean caseSensitive) {
        this(baseString, caseSensitive, null);
    }
    
    public LevenshteinDistance(String baseString, final boolean caseSensitive, @Nullable final Pattern replacePattern) {
        Preconditions.checkNotNull((Object)baseString);
        this.caseSensitive = caseSensitive;
        this.replacePattern = replacePattern;
        baseString = (caseSensitive ? baseString : baseString.toLowerCase(Locale.ROOT));
        baseString = ((replacePattern != null) ? replacePattern.matcher(baseString).replaceAll("") : baseString);
        this.baseString = baseString;
    }
    
    @Nullable
    public Integer apply(String input) {
        if (input == null) {
            return null;
        }
        if (this.replacePattern != null) {
            input = this.replacePattern.matcher(input).replaceAll("");
        }
        if (this.caseSensitive) {
            return distance(this.baseString, input);
        }
        return distance(this.baseString, input.toLowerCase(Locale.ROOT));
    }
    
    public static int distance(final String s, final String t) {
        if (s == null || t == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        final int n = s.length();
        final int m = t.length();
        if (n == 0) {
            return m;
        }
        if (m == 0) {
            return n;
        }
        int[] p = new int[n + 1];
        int[] d = new int[n + 1];
        for (int i = 0; i <= n; ++i) {
            p[i] = i;
        }
        for (int j = 1; j <= m; ++j) {
            final char tj = t.charAt(j - 1);
            d[0] = j;
            for (int i = 1; i <= n; ++i) {
                final int cost = (s.charAt(i - 1) != tj) ? 1 : 0;
                d[i] = Math.min(Math.min(d[i - 1] + 1, p[i] + 1), p[i - 1] + cost);
            }
            final int[] _d = p;
            p = d;
            d = _d;
        }
        return p[n];
    }
    
    static {
        STANDARD_CHARS = Pattern.compile("[ _\\-]");
    }
}
