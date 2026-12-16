// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

public final class DoubleFormatUtil
{
    private static final long[] POWERS_OF_TEN_LONG;
    private static final double[] POWERS_OF_TEN_DOUBLE;
    
    private DoubleFormatUtil() {
    }
    
    public static void formatDouble(final double source, final int decimals, final int precision, final StringBuffer target) {
        final int scale = (Math.abs(source) >= 1.0) ? decimals : precision;
        if (tooManyDigitsUsed(source, scale) || tooCloseToRound(source, scale)) {
            formatDoublePrecise(source, decimals, precision, target);
        }
        else {
            formatDoubleFast(source, decimals, precision, target);
        }
    }
    
    public static void formatDoublePrecise(double source, final int decimals, final int precision, final StringBuffer target) {
        if (isRoundedToZero(source, decimals, precision)) {
            target.append('0');
            return;
        }
        if (Double.isNaN(source) || Double.isInfinite(source)) {
            target.append(Double.toString(source));
            return;
        }
        final boolean negative = source < 0.0;
        if (negative) {
            source = -source;
            target.append('-');
        }
        final int scale = (source >= 1.0) ? decimals : precision;
        final String s = Double.toString(source);
        if (source >= 0.001 && source < 1.0E7) {
            final int dot = s.indexOf(46);
            String decS = s.substring(dot + 1);
            int decLength = decS.length();
            if (scale >= decLength) {
                if ("0".equals(decS)) {
                    target.append(s.substring(0, dot));
                }
                else {
                    target.append(s);
                    for (int l = target.length() - 1; l >= 0 && target.charAt(l) == '0'; --l) {
                        target.setLength(l);
                    }
                }
                return;
            }
            if (scale + 1 < decLength) {
                decLength = scale + 1;
                decS = decS.substring(0, decLength);
            }
            final long intP = Long.parseLong(s.substring(0, dot));
            final long decP = Long.parseLong(decS);
            format(target, scale, intP, decP);
        }
        else {
            final int dot = s.indexOf(46);
            assert dot >= 0;
            final int exp = s.indexOf(69);
            assert exp >= 0;
            int exposant = Integer.parseInt(s.substring(exp + 1));
            final String intS = s.substring(0, dot);
            final String decS2 = s.substring(dot + 1, exp);
            final int decLength2 = decS2.length();
            if (exposant >= 0) {
                final int digits = decLength2 - exposant;
                if (digits <= 0) {
                    target.append(intS);
                    target.append(decS2);
                    for (int i = -digits; i > 0; --i) {
                        target.append('0');
                    }
                }
                else if (digits <= scale) {
                    target.append(intS);
                    target.append(decS2.substring(0, exposant));
                    target.append('.');
                    target.append(decS2.substring(exposant));
                }
                else {
                    final long intP2 = Long.parseLong(intS) * tenPow(exposant) + Long.parseLong(decS2.substring(0, exposant));
                    final long decP2 = Long.parseLong(decS2.substring(exposant, exposant + scale + 1));
                    format(target, scale, intP2, decP2);
                }
            }
            else {
                exposant = -exposant;
                final int digits = scale - exposant + 1;
                if (digits < 0) {
                    target.append('0');
                }
                else if (digits == 0) {
                    final long decP3 = Long.parseLong(intS);
                    format(target, scale, 0L, decP3);
                }
                else if (decLength2 < digits) {
                    final long decP3 = Long.parseLong(intS) * tenPow(decLength2 + 1) + Long.parseLong(decS2) * 10L;
                    format(target, exposant + decLength2, 0L, decP3);
                }
                else {
                    final long subDecP = Long.parseLong(decS2.substring(0, digits));
                    final long decP2 = Long.parseLong(intS) * tenPow(digits) + subDecP;
                    format(target, scale, 0L, decP2);
                }
            }
        }
    }
    
    private static boolean isRoundedToZero(final double source, final int decimals, final int precision) {
        return source == 0.0 || Math.abs(source) < 4.999999999999999 / tenPowDouble(Math.max(decimals, precision) + 1);
    }
    
    public static long tenPow(final int n) {
        assert n >= 0;
        return (n < DoubleFormatUtil.POWERS_OF_TEN_LONG.length) ? DoubleFormatUtil.POWERS_OF_TEN_LONG[n] : ((long)Math.pow(10.0, n));
    }
    
    private static double tenPowDouble(final int n) {
        assert n >= 0;
        return (n < DoubleFormatUtil.POWERS_OF_TEN_DOUBLE.length) ? DoubleFormatUtil.POWERS_OF_TEN_DOUBLE[n] : Math.pow(10.0, n);
    }
    
    private static void format(final StringBuffer target, int scale, long intP, long decP) {
        if (decP != 0L) {
            decP += 5L;
            decP /= 10L;
            if (decP >= tenPowDouble(scale)) {
                ++intP;
                decP -= tenPow(scale);
            }
            if (decP != 0L) {
                while (decP % 10L == 0L) {
                    decP /= 10L;
                    --scale;
                }
            }
        }
        target.append(intP);
        if (decP != 0L) {
            target.append('.');
            while (scale > 0) {
                if (scale > 18) {
                    if (decP >= tenPowDouble(--scale)) {
                        break;
                    }
                }
                else if (decP >= tenPow(--scale)) {
                    break;
                }
                target.append('0');
            }
            target.append(decP);
        }
    }
    
    public static void formatDoubleFast(double source, final int decimals, final int precision, final StringBuffer target) {
        if (isRoundedToZero(source, decimals, precision)) {
            target.append('0');
            return;
        }
        if (Double.isNaN(source) || Double.isInfinite(source)) {
            target.append(Double.toString(source));
            return;
        }
        final boolean isPositive = source >= 0.0;
        source = Math.abs(source);
        int scale = (source >= 1.0) ? decimals : precision;
        long intPart = (long)Math.floor(source);
        final double tenScale = tenPowDouble(scale);
        final double fracUnroundedPart = (source - intPart) * tenScale;
        long fracPart = Math.round(fracUnroundedPart);
        if (fracPart >= tenScale) {
            ++intPart;
            fracPart = Math.round(fracPart - tenScale);
        }
        if (fracPart != 0L) {
            while (fracPart % 10L == 0L) {
                fracPart /= 10L;
                --scale;
            }
        }
        if (intPart != 0L || fracPart != 0L) {
            if (!isPositive) {
                target.append('-');
            }
            target.append(intPart);
            if (fracPart != 0L) {
                target.append('.');
                while (scale > 0 && fracPart < tenPowDouble(--scale)) {
                    target.append('0');
                }
                target.append(fracPart);
            }
        }
        else {
            target.append('0');
        }
    }
    
    public static int getExponant(final double value) {
        long exp = Double.doubleToRawLongBits(value) & 0x7FF0000000000000L;
        exp >>= 52;
        return (int)(exp - 1023L);
    }
    
    private static boolean tooManyDigitsUsed(final double source, final int scale) {
        final double decExp = Math.log10(source);
        return scale >= 308 || decExp + scale >= 14.5;
    }
    
    private static boolean tooCloseToRound(double source, final int scale) {
        source = Math.abs(source);
        final long intPart = (long)Math.floor(source);
        final double fracPart = (source - intPart) * tenPowDouble(scale);
        final double decExp = Math.log10(source);
        final double range = (decExp + scale >= 12.0) ? 0.1 : 0.001;
        final double distanceToRound1 = Math.abs(fracPart - Math.floor(fracPart));
        final double distanceToRound2 = Math.abs(fracPart - Math.floor(fracPart) - 0.5);
        return distanceToRound1 <= range || distanceToRound2 <= range;
    }
    
    static {
        POWERS_OF_TEN_LONG = new long[19];
        POWERS_OF_TEN_DOUBLE = new double[30];
        DoubleFormatUtil.POWERS_OF_TEN_LONG[0] = 1L;
        for (int i = 1; i < DoubleFormatUtil.POWERS_OF_TEN_LONG.length; ++i) {
            DoubleFormatUtil.POWERS_OF_TEN_LONG[i] = DoubleFormatUtil.POWERS_OF_TEN_LONG[i - 1] * 10L;
        }
        for (int i = 0; i < DoubleFormatUtil.POWERS_OF_TEN_DOUBLE.length; ++i) {
            DoubleFormatUtil.POWERS_OF_TEN_DOUBLE[i] = Double.parseDouble("1e" + i);
        }
    }
}
