// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

public class Wildcard
{
    protected static final String PATH_MATCH = "**";
    protected static final String PATH_SEPARATORS = "/\\";
    
    public static boolean match(final CharSequence string, final CharSequence pattern) {
        return match(string, pattern, 0, 0);
    }
    
    public static boolean equalsOrMatch(final CharSequence string, final CharSequence pattern) {
        return string.equals(pattern) || match(string, pattern, 0, 0);
    }
    
    private static boolean match(final CharSequence string, final CharSequence pattern, int sNdx, int pNdx) {
        final int pLen = pattern.length();
        if (pLen == 1 && pattern.charAt(0) == '*') {
            return true;
        }
        final int sLen = string.length();
        boolean nextIsNotWildcard = false;
        while (sNdx < sLen) {
            if (pNdx >= pLen) {
                return false;
            }
            final char p = pattern.charAt(pNdx);
            if (!nextIsNotWildcard) {
                if (p == '\\') {
                    ++pNdx;
                    nextIsNotWildcard = true;
                    continue;
                }
                if (p == '?') {
                    ++sNdx;
                    ++pNdx;
                    continue;
                }
                if (p == '*') {
                    char pNext = '\0';
                    if (pNdx + 1 < pLen) {
                        pNext = pattern.charAt(pNdx + 1);
                    }
                    if (pNext == '*') {
                        ++pNdx;
                        continue;
                    }
                    ++pNdx;
                    for (int i = string.length(); i >= sNdx; --i) {
                        if (match(string, pattern, i, pNdx)) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            else {
                nextIsNotWildcard = false;
            }
            if (p != string.charAt(sNdx)) {
                return false;
            }
            ++sNdx;
            ++pNdx;
        }
        while (pNdx < pLen && pattern.charAt(pNdx) == '*') {
            ++pNdx;
        }
        return pNdx >= pLen;
    }
    
    public static int matchOne(final String src, final String... patterns) {
        for (int i = 0; i < patterns.length; ++i) {
            if (match(src, patterns[i])) {
                return i;
            }
        }
        return -1;
    }
    
    public static int matchPathOne(final String path, final String... patterns) {
        for (int i = 0; i < patterns.length; ++i) {
            if (matchPath(path, patterns[i])) {
                return i;
            }
        }
        return -1;
    }
    
    public static boolean matchPath(final String path, final String pattern) {
        final String[] pathElements = StringUtil.splitc(path, "/\\");
        final String[] patternElements = StringUtil.splitc(pattern, "/\\");
        return matchTokens(pathElements, patternElements);
    }
    
    protected static boolean matchTokens(final String[] tokens, final String[] patterns) {
        int patNdxStart;
        int patNdxEnd;
        int tokNdxStart;
        int tokNdxEnd;
        for (patNdxStart = 0, patNdxEnd = patterns.length - 1, tokNdxStart = 0, tokNdxEnd = tokens.length - 1; patNdxStart <= patNdxEnd && tokNdxStart <= tokNdxEnd; ++patNdxStart, ++tokNdxStart) {
            final String patDir = patterns[patNdxStart];
            if (patDir.equals("**")) {
                break;
            }
            if (!match(tokens[tokNdxStart], patDir)) {
                return false;
            }
        }
        if (tokNdxStart > tokNdxEnd) {
            for (int i = patNdxStart; i <= patNdxEnd; ++i) {
                if (!patterns[i].equals("**")) {
                    return false;
                }
            }
            return true;
        }
        if (patNdxStart > patNdxEnd) {
            return false;
        }
        while (patNdxStart <= patNdxEnd && tokNdxStart <= tokNdxEnd) {
            final String patDir = patterns[patNdxEnd];
            if (patDir.equals("**")) {
                break;
            }
            if (!match(tokens[tokNdxEnd], patDir)) {
                return false;
            }
            --patNdxEnd;
            --tokNdxEnd;
        }
        if (tokNdxStart > tokNdxEnd) {
            for (int i = patNdxStart; i <= patNdxEnd; ++i) {
                if (!patterns[i].equals("**")) {
                    return false;
                }
            }
            return true;
        }
        while (patNdxStart != patNdxEnd && tokNdxStart <= tokNdxEnd) {
            int patIdxTmp = -1;
            for (int j = patNdxStart + 1; j <= patNdxEnd; ++j) {
                if (patterns[j].equals("**")) {
                    patIdxTmp = j;
                    break;
                }
            }
            if (patIdxTmp == patNdxStart + 1) {
                ++patNdxStart;
            }
            else {
                final int patLength = patIdxTmp - patNdxStart - 1;
                final int strLength = tokNdxEnd - tokNdxStart + 1;
                int ndx = -1;
                int k = 0;
            Label_0293:
                while (k <= strLength - patLength) {
                    for (int l = 0; l < patLength; ++l) {
                        final String subPat = patterns[patNdxStart + l + 1];
                        final String subStr = tokens[tokNdxStart + k + l];
                        if (!match(subStr, subPat)) {
                            ++k;
                            continue Label_0293;
                        }
                    }
                    ndx = tokNdxStart + k;
                    break;
                }
                if (ndx == -1) {
                    return false;
                }
                patNdxStart = patIdxTmp;
                tokNdxStart = ndx + patLength;
            }
        }
        for (int i = patNdxStart; i <= patNdxEnd; ++i) {
            if (!patterns[i].equals("**")) {
                return false;
            }
        }
        return true;
    }
}
