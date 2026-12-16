// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.schubfach;

public final class DoubleToDecimal
{
    static final int P = 53;
    private static final int W = 11;
    static final int Q_MIN = -1074;
    static final int Q_MAX = 971;
    static final int E_MIN = -323;
    static final int E_MAX = 309;
    static final long C_TINY = 3L;
    static final int K_MIN = -324;
    static final int K_MAX = 292;
    static final int H = 17;
    private static final long C_MIN = 4503599627370496L;
    private static final int BQ_MASK = 2047;
    private static final long T_MASK = 4503599627370495L;
    private static final long MASK_63 = Long.MAX_VALUE;
    private static final int MASK_28 = 268435455;
    private static final int NON_SPECIAL = 0;
    private static final int PLUS_ZERO = 1;
    private static final int MINUS_ZERO = 2;
    private static final int PLUS_INF = 3;
    private static final int MINUS_INF = 4;
    private static final int NAN = 5;
    public final int MAX_CHARS = 24;
    private final byte[] bytes;
    private int index;
    
    private DoubleToDecimal() {
        this.bytes = new byte[24];
    }
    
    public static String toString(final double v) {
        return new DoubleToDecimal().toDecimalString(v);
    }
    
    private String toDecimalString(final double v) {
        switch (this.toDecimal(v)) {
            case 0: {
                return this.charsToString();
            }
            case 1: {
                return "0.0";
            }
            case 2: {
                return "-0.0";
            }
            case 3: {
                return "Infinity";
            }
            case 4: {
                return "-Infinity";
            }
            default: {
                return "NaN";
            }
        }
    }
    
    private int toDecimal(final double v) {
        final long bits = Double.doubleToRawLongBits(v);
        final long t = bits & 0xFFFFFFFFFFFFFL;
        final int bq = (int)(bits >>> 52) & 0x7FF;
        if (bq < 2047) {
            this.index = -1;
            if (bits < 0L) {
                this.append(45);
            }
            if (bq != 0) {
                final int mq = 1075 - bq;
                final long c = 0x10000000000000L | t;
                if (0 < mq & mq < 53) {
                    final long f = c >> mq;
                    if (f << mq == c) {
                        return this.toChars(f, 0);
                    }
                }
                return this.toDecimal(-mq, c, 0);
            }
            if (t != 0L) {
                return (t < 3L) ? this.toDecimal(-1074, 10L * t, -1) : this.toDecimal(-1074, t, 0);
            }
            return (bits == 0L) ? 1 : 2;
        }
        else {
            if (t != 0L) {
                return 5;
            }
            return (bits > 0L) ? 3 : 4;
        }
    }
    
    private int toDecimal(final int q, final long c, final int dk) {
        final int out = (int)c & 0x1;
        final long cb = c << 2;
        final long cbr = cb + 2L;
        long cbl;
        int k;
        if (c != 4503599627370496L | q == -1074) {
            cbl = cb - 2L;
            k = MathUtils.flog10pow2(q);
        }
        else {
            cbl = cb - 1L;
            k = MathUtils.flog10threeQuartersPow2(q);
        }
        final int h = q + MathUtils.flog2pow10(-k) + 2;
        final long g1 = MathUtils.g1(k);
        final long g2 = MathUtils.g0(k);
        final long vb = rop(g1, g2, cb << h);
        final long vbl = rop(g1, g2, cbl << h);
        final long vbr = rop(g1, g2, cbr << h);
        final long s = vb >> 2;
        if (s >= 100L) {
            final long sp10 = 10L * MathUtils.multiplyHigh(s, 1844674407370955168L);
            final long tp10 = sp10 + 10L;
            final boolean upin = vbl + out <= sp10 << 2;
            final boolean wpin = (tp10 << 2) + out <= vbr;
            if (upin != wpin) {
                return this.toChars(upin ? sp10 : tp10, k);
            }
        }
        final long t = s + 1L;
        final boolean uin = vbl + out <= s << 2;
        final boolean win = (t << 2) + out <= vbr;
        if (uin != win) {
            return this.toChars(uin ? s : t, k + dk);
        }
        final long cmp = vb - (s + t << 1);
        return this.toChars((cmp < 0L || (cmp == 0L && (s & 0x1L) == 0x0L)) ? s : t, k + dk);
    }
    
    private static long rop(final long g1, final long g0, final long cp) {
        final long x1 = MathUtils.multiplyHigh(g0, cp);
        final long y0 = g1 * cp;
        final long y2 = MathUtils.multiplyHigh(g1, cp);
        final long z = (y0 >>> 1) + x1;
        final long vbp = y2 + (z >>> 63);
        return vbp | (z & Long.MAX_VALUE) + Long.MAX_VALUE >>> 63;
    }
    
    private int toChars(long f, int e) {
        int len = MathUtils.flog10pow2(64 - Long.numberOfLeadingZeros(f));
        if (f >= MathUtils.pow10(len)) {
            ++len;
        }
        f *= MathUtils.pow10(17 - len);
        e += len;
        final long hm = MathUtils.multiplyHigh(f, 193428131138340668L) >>> 20;
        final int l = (int)(f - 100000000L * hm);
        final int h = (int)(hm * 1441151881L >>> 57);
        final int m = (int)(hm - 100000000 * h);
        if (0 < e && e <= 7) {
            return this.toChars1(h, m, l, e);
        }
        if (-3 < e && e <= 0) {
            return this.toChars2(h, m, l, e);
        }
        return this.toChars3(h, m, l, e);
    }
    
    private int toChars1(final int h, final int m, final int l, final int e) {
        this.appendDigit(h);
        int y = this.y(m);
        int i;
        for (i = 1; i < e; ++i) {
            final int t = 10 * y;
            this.appendDigit(t >>> 28);
            y = (t & 0xFFFFFFF);
        }
        this.append(46);
        while (i <= 8) {
            final int t = 10 * y;
            this.appendDigit(t >>> 28);
            y = (t & 0xFFFFFFF);
            ++i;
        }
        this.lowDigits(l);
        return 0;
    }
    
    private int toChars2(final int h, final int m, final int l, int e) {
        this.appendDigit(0);
        this.append(46);
        while (e < 0) {
            this.appendDigit(0);
            ++e;
        }
        this.appendDigit(h);
        this.append8Digits(m);
        this.lowDigits(l);
        return 0;
    }
    
    private int toChars3(final int h, final int m, final int l, final int e) {
        this.appendDigit(h);
        this.append(46);
        this.append8Digits(m);
        this.lowDigits(l);
        this.exponent(e - 1);
        return 0;
    }
    
    private void lowDigits(final int l) {
        if (l != 0) {
            this.append8Digits(l);
        }
        this.removeTrailingZeroes();
    }
    
    private void append8Digits(final int m) {
        int y = this.y(m);
        for (int i = 0; i < 8; ++i) {
            final int t = 10 * y;
            this.appendDigit(t >>> 28);
            y = (t & 0xFFFFFFF);
        }
    }
    
    private void removeTrailingZeroes() {
        while (this.bytes[this.index] == 48) {
            --this.index;
        }
        if (this.bytes[this.index] == 46) {
            ++this.index;
        }
    }
    
    private int y(final int a) {
        return (int)(MathUtils.multiplyHigh((long)(a + 1) << 28, 193428131138340668L) >>> 20) - 1;
    }
    
    private void exponent(int e) {
        this.append(69);
        if (e < 0) {
            this.append(45);
            e = -e;
        }
        if (e < 10) {
            this.appendDigit(e);
            return;
        }
        if (e >= 100) {
            final int d = e * 1311 >>> 17;
            this.appendDigit(d);
            e -= 100 * d;
        }
        final int d = e * 103 >>> 10;
        this.appendDigit(d);
        this.appendDigit(e - 10 * d);
    }
    
    private void append(final int c) {
        this.bytes[++this.index] = (byte)c;
    }
    
    private void appendDigit(final int d) {
        this.bytes[++this.index] = (byte)(48 + d);
    }
    
    private String charsToString() {
        return new String(this.bytes, 0, 0, this.index + 1);
    }
}
