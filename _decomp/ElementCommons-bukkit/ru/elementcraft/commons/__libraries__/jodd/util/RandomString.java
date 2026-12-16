// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.security.SecureRandom;

public class RandomString
{
    protected static final char[] ALPHA_RANGE;
    protected static final char[] ALPHA_NUMERIC_RANGE;
    protected static final RandomString INSTANCE;
    protected final SecureRandom rnd;
    
    public static RandomString get() {
        return RandomString.INSTANCE;
    }
    
    public RandomString() {
        this.rnd = new SecureRandom();
    }
    
    public String random(int count, final char[] chars) {
        if (count == 0) {
            return "";
        }
        final char[] result = new char[count];
        while (count-- > 0) {
            result[count] = chars[this.rnd.nextInt(chars.length)];
        }
        return new String(result);
    }
    
    public String random(final int count, final String chars) {
        return this.random(count, chars.toCharArray());
    }
    
    public String random(int count, final char start, final char end) {
        if (count == 0) {
            return "";
        }
        final char[] result = new char[count];
        final int len = end - start + 1;
        while (count-- > 0) {
            result[count] = (char)(this.rnd.nextInt(len) + start);
        }
        return new String(result);
    }
    
    public String randomAscii(final int count) {
        return this.random(count, ' ', '~');
    }
    
    public String randomNumeric(final int count) {
        return this.random(count, '0', '9');
    }
    
    public String randomRanges(int count, final char... ranges) {
        if (count == 0) {
            return "";
        }
        int i = 0;
        int len = 0;
        final int[] lens = new int[ranges.length];
        while (i < ranges.length) {
            final int gap = ranges[i + 1] - ranges[i] + 1;
            len += gap;
            lens[i] = len;
            i += 2;
        }
        final char[] result = new char[count];
        while (count-- > 0) {
            char c = '\0';
            int r = this.rnd.nextInt(len);
            for (i = 0; i < ranges.length; i += 2) {
                if (r < lens[i]) {
                    r += ranges[i];
                    if (i != 0) {
                        r -= lens[i - 2];
                    }
                    c = (char)r;
                    break;
                }
            }
            result[count] = c;
        }
        return new String(result);
    }
    
    public String randomAlpha(final int count) {
        return this.randomRanges(count, RandomString.ALPHA_RANGE);
    }
    
    public String randomAlphaNumeric(final int count) {
        return this.randomRanges(count, RandomString.ALPHA_NUMERIC_RANGE);
    }
    
    public String randomBase64(final int count) {
        return this.random(count, Base64.CHARS);
    }
    
    static {
        ALPHA_RANGE = new char[] { 'A', 'Z', 'a', 'z' };
        ALPHA_NUMERIC_RANGE = new char[] { '0', '9', 'A', 'Z', 'a', 'z' };
        INSTANCE = new RandomString();
    }
}
