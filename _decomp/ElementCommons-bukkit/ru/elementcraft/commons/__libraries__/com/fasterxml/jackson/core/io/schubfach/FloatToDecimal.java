// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.schubfach;

public final class FloatToDecimal
{
    static final int P = 24;
    private static final int W = 8;
    static final int Q_MIN = -149;
    static final int Q_MAX = 104;
    static final int E_MIN = -44;
    static final int E_MAX = 39;
    static final int C_TINY = 8;
    static final int K_MIN = -45;
    static final int K_MAX = 31;
    static final int H = 9;
    private static final int C_MIN = 8388608;
    private static final int BQ_MASK = 255;
    private static final int T_MASK = 8388607;
    private static final long MASK_32 = 4294967295L;
    private static final int MASK_28 = 268435455;
    private static final int NON_SPECIAL = 0;
    private static final int PLUS_ZERO = 1;
    private static final int MINUS_ZERO = 2;
    private static final int PLUS_INF = 3;
    private static final int MINUS_INF = 4;
    private static final int NAN = 5;
    public final int MAX_CHARS = 15;
    private final byte[] bytes;
    private int index;
    
    private FloatToDecimal() {
        this.bytes = new byte[15];
    }
    
    public static String toString(final float v) {
        return new FloatToDecimal().toDecimalString(v);
    }
    
    private String toDecimalString(final float v) {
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
    
    private int toDecimal(final float v) {
        final int bits = Float.floatToRawIntBits(v);
        final int t = bits & 0x7FFFFF;
        final int bq = bits >>> 23 & 0xFF;
        if (bq < 255) {
            this.index = -1;
            if (bits < 0) {
                this.append(45);
            }
            if (bq != 0) {
                final int mq = 150 - bq;
                final int c = 0x800000 | t;
                if (0 < mq & mq < 24) {
                    final int f = c >> mq;
                    if (f << mq == c) {
                        return this.toChars(f, 0);
                    }
                }
                return this.toDecimal(-mq, c, 0);
            }
            if (t != 0) {
                return (t < 8) ? this.toDecimal(-149, 10 * t, -1) : this.toDecimal(-149, t, 0);
            }
            return (bits == 0) ? 1 : 2;
        }
        else {
            if (t != 0) {
                return 5;
            }
            return (bits > 0) ? 3 : 4;
        }
    }
    
    private int toDecimal(final int q, final int c, final int dk) {
        final int out = c & 0x1;
        final long cb = c << 2;
        final long cbr = cb + 2L;
        long cbl;
        int k;
        if (c != 8388608 | q == -149) {
            cbl = cb - 2L;
            k = MathUtils.flog10pow2(q);
        }
        else {
            cbl = cb - 1L;
            k = MathUtils.flog10threeQuartersPow2(q);
        }
        final int h = q + MathUtils.flog2pow10(-k) + 33;
        final long g = MathUtils.g1(k) + 1L;
        final int vb = rop(g, cb << h);
        final int vbl = rop(g, cbl << h);
        final int vbr = rop(g, cbr << h);
        final int s = vb >> 2;
        if (s >= 100) {
            final int sp10 = 10 * (int)(s * 1717986919L >>> 34);
            final int tp10 = sp10 + 10;
            final boolean upin = vbl + out <= sp10 << 2;
            final boolean wpin = (tp10 << 2) + out <= vbr;
            if (upin != wpin) {
                return this.toChars(upin ? sp10 : tp10, k);
            }
        }
        final int t = s + 1;
        final boolean uin = vbl + out <= s << 2;
        final boolean win = (t << 2) + out <= vbr;
        if (uin != win) {
            return this.toChars(uin ? s : t, k + dk);
        }
        final int cmp = vb - (s + t << 1);
        return this.toChars((cmp < 0 || (cmp == 0 && (s & 0x1) == 0x0)) ? s : t, k + dk);
    }
    
    private static int rop(final long g, final long cp) {
        final long x1 = MathUtils.multiplyHigh(g, cp);
        final long vbp = x1 >>> 31;
        return (int)(vbp | (x1 & 0xFFFFFFFFL) + 4294967295L >>> 32);
    }
    
    private int toChars(int f, int e) {
        int len = MathUtils.flog10pow2(32 - Integer.numberOfLeadingZeros(f));
        if (f >= MathUtils.pow10(len)) {
            ++len;
        }
        f *= (int)MathUtils.pow10(9 - len);
        e += len;
        final int h = (int)(f * 1441151881L >>> 57);
        final int l = f - 100000000 * h;
        if (0 < e && e <= 7) {
            return this.toChars1(h, l, e);
        }
        if (-3 < e && e <= 0) {
            return this.toChars2(h, l, e);
        }
        return this.toChars3(h, l, e);
    }
    
    private int toChars1(final int h, final int l, final int e) {
        this.appendDigit(h);
        int y = this.y(l);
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
        this.removeTrailingZeroes();
        return 0;
    }
    
    private int toChars2(final int h, final int l, int e) {
        this.appendDigit(0);
        this.append(46);
        while (e < 0) {
            this.appendDigit(0);
            ++e;
        }
        this.appendDigit(h);
        this.append8Digits(l);
        this.removeTrailingZeroes();
        return 0;
    }
    
    private int toChars3(final int h, final int l, final int e) {
        this.appendDigit(h);
        this.append(46);
        this.append8Digits(l);
        this.removeTrailingZeroes();
        this.exponent(e - 1);
        return 0;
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
